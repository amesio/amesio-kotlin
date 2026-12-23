// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * List the members of a workspace.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.workspaces.listWorkspaceStaff
 */
class ClientV1WorkspacesReadWorkspaceStaffCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/staff",
    method = "get",
    headers = headers,
    params = params,
    query = query)
