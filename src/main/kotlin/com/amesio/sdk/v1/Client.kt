// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1

import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.time.Duration
import java.util.UUID
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

/**
 * HTTP client for communicating with the Amesio API.
 *
 * Every request carries `X-User-Agent`: `amesio-kotlin/<version>`, behind any [userAgentProducts],
 * such as `my-crm-sync/2.1.0 amesio-kotlin/1.2.3`. The SDK never sets `User-Agent`, which stays the
 * JDK's own. A header in [headers] is sent as given, and an `X-User-Agent` there replaces the SDK's.
 * [telemetryDisabled], or the environment variable `AMESIO_TELEMETRY_DISABLED` set to `1` or `true`,
 * sends no `X-User-Agent`.
 *
 * @param endpoint Base URL for the API.
 * @param apiKey Workspace API key, sent in the `X-API-Key` header.
 * @param headers Default headers to include in every request.
 * @param timeout Request timeout in seconds.
 * @param maxRetries Maximum number of retries for retryable errors.
 * @param retryBaseDelay Base delay in seconds for exponential backoff.
 * @param accessToken OAuth access token of an installed app, sent as `Authorization: Bearer <token>`.
 *   Pass [apiKey] or [accessToken], not both; an empty string counts as not given.
 * @param userAgentProducts What is built on this SDK, named in front of `amesio-kotlin/<version>` in the order given,
 *   such as `listOf("my-crm-sync/2.1.0")`. Each entry is one `name/version` product of RFC 9110 token characters, at
 *   most 64 characters long; any other entry is ignored, and only the first 8 valid entries are kept.
 * @param telemetryDisabled Send no `X-User-Agent`, and ignore [userAgentProducts]; headers in [headers] still go out
 *   untouched. Setting the environment variable `AMESIO_TELEMETRY_DISABLED` to `1` or `true`
 *   (any case) has the same effect.
 * @throws IllegalArgumentException When both [apiKey] and [accessToken] are given.
 */
class Client(
    private val endpoint: String = "https://api.amesio.com",
    private val apiKey: String? = null,
    private val headers: Map<String, String> = emptyMap(),
    private val timeout: Long = 30,
    private val maxRetries: Int = 3,
    private val retryBaseDelay: Double = 0.5,
    private val accessToken: String? = null,
    userAgentProducts: List<String> = emptyList(),
    telemetryDisabled: Boolean = false
) : AutoCloseable {

    companion object {
        const val VERSION = "1.0.8"

        /** The SDK's own product. Each client puts its own products in front of it. */
        private const val USER_AGENT = "amesio-kotlin/$VERSION"

        /** One `name/version` product, both halves RFC 9110 token characters. */
        private val USER_AGENT_PRODUCT = Regex("[!#$%&'*+.^_`|~0-9A-Za-z-]+/[!#$%&'*+.^_`|~0-9A-Za-z-]+")

        private const val MAX_USER_AGENT_PRODUCTS = 8

        private const val MAX_USER_AGENT_PRODUCT_LENGTH = 64

        /**
         * An entry that is not a valid product is dropped rather than thrown on: a library
         * passing an unset version must not break its users' requests. A Java caller's list
         * can still hold a null, hence `filterNotNull`.
         */
        private fun userAgentWith(products: List<String>): String {
            val kept = products
                .filterNotNull()
                .filter { it.length <= MAX_USER_AGENT_PRODUCT_LENGTH && USER_AGENT_PRODUCT.matches(it) }
                .take(MAX_USER_AGENT_PRODUCTS)

            return (kept + USER_AGENT).joinToString(" ")
        }

        // A security manager may refuse the read; telemetry then stays as configured.
        private fun isTelemetryDisabledByEnvironment(): Boolean {
            val value = try {
                System.getenv("AMESIO_TELEMETRY_DISABLED")
            } catch (e: SecurityException) {
                null
            }

            if (value == null) {
                return false
            }

            val flag = value.trim().lowercase()

            return flag == "1" || flag == "true"
        }
    }

    // First in declaration order, so it runs before any header or HTTP client is built.
    init {
        require(apiKey.isNullOrEmpty() || accessToken.isNullOrEmpty()) {
            "Pass either apiKey or accessToken to the Amesio client, not both."
        }
    }

    private val sendsXUserAgent: Boolean = !telemetryDisabled && !isTelemetryDisabledByEnvironment()

    private val defaultHeaders: Map<String, String> = buildMap {
        if (sendsXUserAgent) {
            put("X-User-Agent", userAgentWith(userAgentProducts))
        }
        // The caller's own headers win over the SDK's, in whatever case they are spelled.
        for ((name, value) in headers) {
            keys.removeAll { it.equals(name, ignoreCase = true) }
            put(name, value)
        }
        if (!apiKey.isNullOrEmpty()) {
            put("X-API-Key", apiKey)
        }
        if (!accessToken.isNullOrEmpty()) {
            put("Authorization", "Bearer $accessToken")
        }
    }

    private val httpClient: HttpClient = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(timeout))
        .build()

    private fun isRetryable(statusCode: Int): Boolean {
        return statusCode == 429 || statusCode >= 500
    }

    private fun raiseForStatus(result: CommandResult) {
        val status = result.statusCode.toInt()

        if (status in 200..299) return

        val message = summarize(status, result.body)

        throw when (status) {
            400 -> ValidationException(message, status, result.body)
            401 -> UnauthorizedException(message, status, result.body)
            403 -> ForbiddenException(message, status, result.body)
            404 -> NotFoundException(message, status, result.body)
            409 -> ConflictException(message, status, result.body)
            429 -> RateLimitException(message, status, result.body)
            in 500..599 -> ServerException(message, status, result.body)
            else -> ServerException(message, status, result.body)
        }
    }

    /**
     * A one-line message for an error response: the status, the envelope's
     * `code` and `details.code`, and its `message` (`HTTP 404 NotFound: Not found`).
     * A body that is not the JSON error envelope is quoted, cut to 200 characters.
     */
    private fun summarize(status: Int, body: String?): String {
        val prefix = "HTTP $status"

        if (body.isNullOrBlank()) return prefix

        val envelope = try {
            Json.parseToJsonElement(body) as? JsonObject
        } catch (e: Exception) {
            null
        }

        val code = (envelope?.get("code") as? JsonPrimitive)?.content
        val detail = ((envelope?.get("details") as? JsonObject)?.get("code") as? JsonPrimitive)?.content
        val message = (envelope?.get("message") as? JsonPrimitive)?.content

        if (code == null && message == null) {
            val trimmed = body.trim()

            return "$prefix: " + if (trimmed.length > 200) trimmed.take(200) + "..." else trimmed
        }

        return buildString {
            append(prefix)
            if (code != null) append(" ").append(code)
            if (detail != null) append(" (").append(detail).append(")")
            if (message != null) append(": ").append(message)
        }
    }

    /**
     * The client's headers for one call. A credential given to [send] replaces every
     * credential header the client would send, however it was spelled in [headers]. Built
     * on a copy, so the client and concurrent calls never see another call's credential.
     */
    private fun headersFor(apiKey: String?, accessToken: String?): Map<String, String> {
        val hasApiKey = !apiKey.isNullOrEmpty()
        val hasAccessToken = !accessToken.isNullOrEmpty()

        require(!(hasApiKey && hasAccessToken)) { "Pass either apiKey or accessToken to send, not both." }

        if (!hasApiKey && !hasAccessToken) {
            return defaultHeaders
        }

        val credential = if (!apiKey.isNullOrEmpty()) "X-API-Key" to apiKey else "Authorization" to "Bearer $accessToken"

        return defaultHeaders.filterKeys {
            !it.equals("X-API-Key", ignoreCase = true) && !it.equals("Authorization", ignoreCase = true)
        } + credential
    }

    /**
     * Send a command to the API with automatic retries.
     *
     * An [apiKey] or [accessToken] given here authenticates this request, and every retry of
     * it, instead of the client's credential: the client's `X-API-Key` and `Authorization`
     * headers, from its credential or its `headers`, are left out. Headers set on the command
     * still win. The client itself is unchanged.
     *
     * @param command The command instance to execute against the API.
     * @param raiseOnError If true, raises typed exceptions on non-2xx responses.
     * @param apiKey Workspace API key for this request only, sent in the `X-API-Key` header.
     * @param accessToken OAuth access token for this request only, sent as `Authorization: Bearer <token>`.
     * @return A CommandResult with success flag, status code, headers, and body.
     * @throws IllegalArgumentException When both [apiKey] and [accessToken] are given; no request is sent.
     */
    fun send(
        command: Command,
        raiseOnError: Boolean = true,
        apiKey: String? = null,
        accessToken: String? = null
    ): CommandResult {
        var lastResult: CommandResult? = null
        val callHeaders = headersFor(apiKey, accessToken)

        // A retried POST that reached the server the first time would create the
        // record twice. One key per logical call, minted before the loop, lets the
        // server recognise every attempt as the same request; it rides on a copy of
        // the defaults so the caller's command is left as it was built.
        val requestHeaders = if (command.needsIdempotencyKey()) {
            callHeaders + ("Idempotency-Key" to UUID.randomUUID().toString())
        } else {
            callHeaders
        }

        for (attempt in 0..maxRetries) {
            val result = command.send(httpClient, endpoint, requestHeaders, Duration.ofSeconds(timeout))
            lastResult = result

            if (result.success) return result

            val status = result.statusCode.toInt()

            if (!isRetryable(status) || attempt == maxRetries) break

            val delay = (retryBaseDelay * Math.pow(2.0, attempt.toDouble()) * 1000).toLong()
            Thread.sleep(delay)
        }

        if (raiseOnError && lastResult != null && !lastResult.success) {
            raiseForStatus(lastResult)
        }

        return lastResult!!
    }

    override fun close() {
        // HttpClient does not require explicit close in Java 11+
    }
}
