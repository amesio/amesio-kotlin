// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * List the time off the calling app wrote.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.staff.listStaffTimeOff
 */
class ClientV1StaffReadTimeOffCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/staff/time-off",
    method = "get",
    headers = headers,
    params = params,
    query = query)
