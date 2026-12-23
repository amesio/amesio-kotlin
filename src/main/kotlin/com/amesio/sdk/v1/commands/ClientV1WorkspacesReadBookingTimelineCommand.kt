// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Read the history of a booking.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.workspaces.readBookingTimeline
 */
class ClientV1WorkspacesReadBookingTimelineCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/bookings/{bookingId}/timeline",
    method = "get",
    headers = headers,
    params = params,
    query = query)
