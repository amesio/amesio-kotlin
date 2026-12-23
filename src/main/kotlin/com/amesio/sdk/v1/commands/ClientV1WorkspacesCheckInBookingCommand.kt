// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Check a booking in at the front desk.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.workspaces.checkInBooking
 */
class ClientV1WorkspacesCheckInBookingCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/bookings/{bookingId}/check-in",
    method = "post",
    headers = headers,
    params = params,
    query = query)
