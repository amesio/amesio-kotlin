// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Read one booking of a workspace by ID.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.workspaces.readWorkspaceBooking
 */
class ClientV1WorkspacesReadWorkspaceBookingCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/bookings/{bookingId}",
    method = "get",
    headers = headers,
    params = params,
    query = query)
