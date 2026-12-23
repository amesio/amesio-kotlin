// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Change a client.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.workspaces.updateClient
 */
class ClientV1WorkspacesUpdateClientCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null,
    body: String? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/clients/{clientId}",
    method = "patch",
    headers = headers,
    params = params,
    query = query,
    body = body)
