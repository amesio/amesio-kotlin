// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Get the authenticated user identity.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.users.whoAmI
 */
class ClientV1UsersWhoamiCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/auth/whoami",
    method = "get",
    headers = headers,
    params = params,
    query = query)
