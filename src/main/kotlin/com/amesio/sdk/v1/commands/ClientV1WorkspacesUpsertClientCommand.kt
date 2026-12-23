// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Find a client by email, phone or external reference, and fill it or create it.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.workspaces.upsertWorkspaceClient
 */
class ClientV1WorkspacesUpsertClientCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null,
    body: String? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/clients/upsert",
    method = "post",
    headers = headers,
    params = params,
    query = query,
    body = body)
