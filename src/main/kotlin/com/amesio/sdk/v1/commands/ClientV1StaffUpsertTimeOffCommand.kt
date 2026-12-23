// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Write a staff member's time off under the app's own reference.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.staff.upsertStaffTimeOff
 */
class ClientV1StaffUpsertTimeOffCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null,
    body: String? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/staff/{memberId}/time-off/{externalRef}",
    method = "put",
    headers = headers,
    params = params,
    query = query,
    body = body)
