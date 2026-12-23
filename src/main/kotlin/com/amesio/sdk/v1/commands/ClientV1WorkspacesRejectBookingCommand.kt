// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Reject a workspace booking.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.workspaces.rejectBooking
 */
class ClientV1WorkspacesRejectBookingCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null,
    body: String? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/bookings/{bookingId}/reject",
    method = "post",
    headers = headers,
    params = params,
    query = query,
    body = body)
