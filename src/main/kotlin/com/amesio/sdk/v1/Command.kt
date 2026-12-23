// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1

import java.net.URI
import java.net.URLEncoder
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.time.Duration
import kotlinx.serialization.json.Json

/**
 * Result of an API command execution.
 */
data class CommandResult(
    val success: Boolean,
    val statusCode: String,
    val headers: Map<String, String>,
    val body: String?
)

/**
 * Encapsulates an API request with typed input and HTTP transport logic.
 */
abstract class Command(
    val path: String,
    val method: String,
    val headers: Map<String, String>,
    val params: Map<String, String>? = null,
    val query: Map<String, Any>? = null,
    val body: String? = null
) {

    companion object {
        private val PATH_PARAM_REGEX = Regex("""\{([a-zA-Z0-9]+)\}""")
    }

    /**
     * Replace path parameter placeholders with actual values.
     */
    private fun compilePath(): String {
        if (params == null) return path

        return PATH_PARAM_REGEX.replace(path) { match ->
            val key = match.groupValues[1]
            // A value is one path segment: `/`, `?` or `#` in it would otherwise
            // change the route, start the query or cut the URL short. URLEncoder
            // is a form encoder, so its `+` for a space becomes `%20`.
            params[key]?.let { URLEncoder.encode(it, Charsets.UTF_8).replace("+", "%20") } ?: match.value
        }
    }

    /**
     * Whether a retry could apply this command twice and the caller has not
     * already named the logical call with an Idempotency-Key.
     */
    internal fun needsIdempotencyKey(): Boolean {
        if (method.uppercase() !in listOf("POST", "PATCH")) return false

        return headers.keys.none { it.equals("Idempotency-Key", ignoreCase = true) }
    }

    /**
     * Execute the command against the API client.
     *
     * @param client The HttpClient to use for sending the request.
     * @param endpoint The base URL for the API.
     * @param defaultHeaders Default headers to include in the request.
     * @param timeout Bound on the whole request, or null for none.
     * @return A CommandResult with success flag, status code, headers, and body.
     */
    fun send(
        client: HttpClient,
        endpoint: String,
        defaultHeaders: Map<String, String>,
        timeout: Duration? = null
    ): CommandResult {
        var url = endpoint + compilePath()

        if (query != null && query.isNotEmpty()) {
            val queryString = query.entries.joinToString("&") { (key, value) ->
                "${URLEncoder.encode(key, Charsets.UTF_8)}=${URLEncoder.encode(value.toString(), Charsets.UTF_8)}"
            }
            url = "$url?$queryString"
        }

        val requestBuilder = HttpRequest.newBuilder()
            .uri(URI.create(url))

        // The client's connectTimeout bounds only the TCP connect; without this a
        // server that accepts and never answers holds the caller forever.
        if (timeout != null) {
            requestBuilder.timeout(timeout)
        }

        // A command header replaces the client's of the same name, in any case:
        // header() adds a value rather than replacing one, so both would go out.
        val clientHeaders = defaultHeaders.filterKeys { name -> headers.keys.none { it.equals(name, ignoreCase = true) } }
        val allHeaders = clientHeaders + headers

        for ((key, value) in allHeaders) {
            requestBuilder.header(key, value)
        }

        when {
            body != null -> {
                requestBuilder.method(method.uppercase(), HttpRequest.BodyPublishers.ofString(body))
                requestBuilder.header("Content-Type", "application/json")
            }
            method.uppercase() in listOf("POST", "PUT", "PATCH") -> {
                requestBuilder.method(method.uppercase(), HttpRequest.BodyPublishers.noBody())
            }
            else -> {
                requestBuilder.method(method.uppercase(), HttpRequest.BodyPublishers.noBody())
            }
        }

        val response = client.send(requestBuilder.build(), HttpResponse.BodyHandlers.ofString())
        val success = response.statusCode() in 200..299

        val responseHeaders = response.headers().map().mapValues { (_, values) ->
            values.joinToString(", ")
        }

        val responseBody = response.body()?.takeIf { it.isNotEmpty() }

        return CommandResult(
            success = success,
            statusCode = response.statusCode().toString(),
            headers = responseHeaders,
            body = responseBody
        )
    }
}
