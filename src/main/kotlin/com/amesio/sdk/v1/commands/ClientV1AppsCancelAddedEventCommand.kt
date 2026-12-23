// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Cancel an event the app added.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.apps.cancelAddedEvent
 */
class ClientV1AppsCancelAddedEventCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/apps/added-events/{externalRef}",
    method = "delete",
    headers = headers,
    params = params,
    query = query)
