# Amesio

[![Maven Central](https://img.shields.io/maven-central/v/com.amesio/amesio-kotlin)](https://central.sonatype.com/artifact/com.amesio/amesio-kotlin)

Official Amesio Kotlin SDK.

📖 **[Documentation](https://amesio.com/business/docs/sdks/kotlin)** · 📦 **[Maven Central](https://central.sonatype.com/artifact/com.amesio/amesio-kotlin)** · 🐙 **[Source](https://github.com/amesio/amesio-kotlin)**

## Install

On **Maven Central**: [`com.amesio:amesio-kotlin`](https://central.sonatype.com/artifact/com.amesio/amesio-kotlin)

```kotlin
implementation("com.amesio:amesio-kotlin:1.0.8")
```

## Supported runtimes

Kotlin on the JVM, Java 21 or later.

## Quick start

```kotlin
import com.amesio.sdk.Client
import com.amesio.sdk.commands.ClientV1UsersWhoamiCommand

val client = Client(apiKey = System.getenv("AMESIO_API_KEY"))

val result = client.send(ClientV1UsersWhoamiCommand(headers = emptyMap(), params = emptyMap()))

println(result.body)
```

`com.amesio.sdk` and `com.amesio.sdk.commands` give the latest API version, the same as `com.amesio.sdk.v1` and
`com.amesio.sdk.v1.commands` today. Import those to stay on that version when a later one ships.

The client talks to `https://api.amesio.com` unless you pass `endpoint`.

## Authentication

| Option | Sent as | For |
|---|---|---|
| `apiKey` | `X-API-Key: <key>` | Server-side code acting for your own workspace. Never ship a key to a browser or an app. |
| `accessToken` | `Authorization: Bearer <token>` | An app's OAuth access token, for workspaces and people who installed it. |

Pass one or the other: both throw an `IllegalArgumentException`. An API key cannot book, move or cancel a booking, charge, or add a client: those take an app's access token.

To send one request with another credential, pass `apiKey` or `accessToken` to `send`:

```kotlin
val result = client.send(
    ClientV1UsersWhoamiCommand(headers = emptyMap(), params = emptyMap()),
    accessToken = "<user-access-token>",
)
```

A credential given to `send` replaces the client's for that request only.

## Errors

`send` throws a typed exception on a non-2xx answer (pass `raiseOnError = false` to get the result instead):
`ValidationException` (400), `UnauthorizedException` (401), `ForbiddenException` (403), `NotFoundException` (404),
`ConflictException` (409), `RateLimitException` (429) and `ServerException` (5xx), all extending the sealed
`AmesioException`, with `statusCode` and `body`.

```kotlin
import com.amesio.sdk.NotFoundException
import com.amesio.sdk.commands.ClientV1WorkspacesReadWorkspaceBookingCommand

try {
    client.send(
        ClientV1WorkspacesReadWorkspaceBookingCommand(
            headers = emptyMap(),
            params = mapOf("workspaceId" to "<workspace-id>", "bookingId" to "<booking-id>")
        )
    )
} catch (e: NotFoundException) {
    println(e.message)
}
```

## Pagination

A list answers `{ "items": [...], "nextCursor": "..." }`. Send the same command again with `cursor` set to
`nextCursor` until it is absent (`body` is the raw JSON text; parse it with your JSON library):

```kotlin
import com.amesio.sdk.commands.ClientV1WorkspacesReadWorkspaceBookingsCommand
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

var cursor: String? = null

do {
    val query = buildMap<String, Any> {
        put("limit", 100)
        cursor?.let { put("cursor", it) }
    }

    val result = client.send(
        ClientV1WorkspacesReadWorkspaceBookingsCommand(
            headers = emptyMap(),
            params = mapOf("workspaceId" to "<workspace-id>"),
            query = query
        )
    )

    val page = Json.parseToJsonElement(result.body!!).jsonObject

    println(page["items"])

    cursor = page["nextCursor"]?.jsonPrimitive?.content
} while (cursor != null)
```

For full usage and API reference, see the [documentation](https://amesio.com/business/docs/sdks/kotlin).

## Telemetry

Every request this SDK sends carries an `X-User-Agent` header naming the SDK and its version, for example
`amesio-kotlin/1.0.0`. Nothing else about the
machine it runs on is collected: never host names, internal IP addresses, directory paths, environment variables,
installed package lists, the language or runtime version, the operating system or the user.

Amesio uses this header only for maintaining API compatibility, debugging, and planning SDK deprecations. It keeps
only aggregate counts per software name and version, never stored with your account, API key or IP address. See the
[Privacy Policy](https://amesio.com/legal/privacy).

To turn it off, pass `telemetryDisabled = true` when you create the client, or set the environment variable
`AMESIO_TELEMETRY_DISABLED=1`.

```kotlin
val client = Client(
    apiKey = System.getenv("AMESIO_API_KEY"),
    telemetryDisabled = true,
)
```

## License

[Apache 2.0](https://github.com/amesio/amesio-kotlin/blob/main/LICENSE)
