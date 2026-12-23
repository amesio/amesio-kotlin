// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1

/**
 * Base exception for all Amesio API errors.
 *
 * @param message Human-readable error message.
 * @param statusCode HTTP status code.
 * @param body Raw response body.
 */
sealed class AmesioException(
    override val message: String = "",
    val statusCode: Int = 0,
    val body: Any? = null
) : RuntimeException(message)

/** Raised when the request input is invalid (400). */
class ValidationException(
    message: String = "",
    statusCode: Int = 400,
    body: Any? = null
) : AmesioException(message, statusCode, body)

/** Raised when authentication fails (401). */
class UnauthorizedException(
    message: String = "",
    statusCode: Int = 401,
    body: Any? = null
) : AmesioException(message, statusCode, body)

/** Raised when the user lacks permission (403). */
class ForbiddenException(
    message: String = "",
    statusCode: Int = 403,
    body: Any? = null
) : AmesioException(message, statusCode, body)

/** Raised when the resource is not found (404). */
class NotFoundException(
    message: String = "",
    statusCode: Int = 404,
    body: Any? = null
) : AmesioException(message, statusCode, body)

/** Raised when a resource conflict occurs (409). */
class ConflictException(
    message: String = "",
    statusCode: Int = 409,
    body: Any? = null
) : AmesioException(message, statusCode, body)

/** Raised when the rate limit is exceeded (429). */
class RateLimitException(
    message: String = "",
    statusCode: Int = 429,
    body: Any? = null
) : AmesioException(message, statusCode, body)

/** Raised when the server encounters an error (5xx). */
class ServerException(
    message: String = "",
    statusCode: Int = 500,
    body: Any? = null
) : AmesioException(message, statusCode, body)
