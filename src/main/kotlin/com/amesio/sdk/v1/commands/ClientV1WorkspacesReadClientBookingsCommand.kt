// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * List a client's bookings.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.workspaces.listWorkspaceClientBookings
 */
class ClientV1WorkspacesReadClientBookingsCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/clients/{clientId}/bookings",
    method = "get",
    headers = headers,
    params = params,
    query = query)
