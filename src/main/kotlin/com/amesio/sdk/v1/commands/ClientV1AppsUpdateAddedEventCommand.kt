// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Change an event the app added.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.apps.updateAddedEvent
 */
class ClientV1AppsUpdateAddedEventCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null,
    body: String? = null) : Command(
    path = "/v1/apps/added-events/{externalRef}",
    method = "patch",
    headers = headers,
    params = params,
    query = query,
    body = body)
