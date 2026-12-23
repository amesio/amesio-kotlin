// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Read one service.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.workspaces.readServiceType
 */
class ClientV1WorkspacesReadServiceTypeCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/service-types/{serviceTypeId}",
    method = "get",
    headers = headers,
    params = params,
    query = query)
