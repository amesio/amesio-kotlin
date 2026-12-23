// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Move a booking to a new range.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.workspaces.rescheduleBooking
 */
class ClientV1WorkspacesRescheduleBookingCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null,
    body: String? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/bookings/{bookingId}/reschedule",
    method = "post",
    headers = headers,
    params = params,
    query = query,
    body = body)
