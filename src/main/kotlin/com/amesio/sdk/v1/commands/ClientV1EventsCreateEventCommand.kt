// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Create a new calendar event.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.events.createEvent
 */
class ClientV1EventsCreateEventCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null,
    body: String? = null) : Command(
    path = "/v1/events",
    method = "post",
    headers = headers,
    params = params,
    query = query,
    body = body)
