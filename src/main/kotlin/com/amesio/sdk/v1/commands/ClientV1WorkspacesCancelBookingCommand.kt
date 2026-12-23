// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Cancel a booking of the workspace.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.workspaces.cancelWorkspaceBooking
 */
class ClientV1WorkspacesCancelBookingCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/bookings/{bookingId}/cancel",
    method = "post",
    headers = headers,
    params = params,
    query = query)
