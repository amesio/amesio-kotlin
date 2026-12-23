// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Archive a client.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.workspaces.archiveClient
 */
class ClientV1WorkspacesArchiveClientCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/clients/{clientId}",
    method = "delete",
    headers = headers,
    params = params,
    query = query)
