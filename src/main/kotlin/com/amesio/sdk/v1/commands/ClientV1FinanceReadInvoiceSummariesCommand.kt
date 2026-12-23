// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * List a workspace's invoices without the payer (paginated).
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.finance.listWorkspaceInvoiceSummaries
 */
class ClientV1FinanceReadInvoiceSummariesCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/invoice-summaries",
    method = "get",
    headers = headers,
    params = params,
    query = query)
