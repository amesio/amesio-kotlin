// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Withdraw time off the app wrote.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.staff.removeStaffTimeOff
 */
class ClientV1StaffRemoveTimeOffCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/staff/{memberId}/time-off/{externalRef}",
    method = "delete",
    headers = headers,
    params = params,
    query = query)
