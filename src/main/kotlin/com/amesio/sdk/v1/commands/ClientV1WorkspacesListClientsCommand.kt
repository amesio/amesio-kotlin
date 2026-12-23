// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * List workspace clients.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.workspaces.listWorkspaceClients
 */
class ClientV1WorkspacesListClientsCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/clients",
    method = "get",
    headers = headers,
    params = params,
    query = query)
