// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * List bookings for a workspace (paginated).
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.workspaces.listWorkspaceBookings
 */
class ClientV1WorkspacesReadWorkspaceBookingsCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/bookings",
    method = "get",
    headers = headers,
    params = params,
    query = query)
