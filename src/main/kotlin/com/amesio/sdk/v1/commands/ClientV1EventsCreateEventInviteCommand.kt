// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Invite a user to an event.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.events.createEventInvite
 */
class ClientV1EventsCreateEventInviteCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null,
    body: String? = null) : Command(
    path = "/v1/events/{eventId}/invites",
    method = "post",
    headers = headers,
    params = params,
    query = query,
    body = body)
