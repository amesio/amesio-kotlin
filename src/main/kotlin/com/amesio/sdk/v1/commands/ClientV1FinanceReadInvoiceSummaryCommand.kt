// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Get one workspace invoice without the payer.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.finance.getWorkspaceInvoiceSummary
 */
class ClientV1FinanceReadInvoiceSummaryCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/workspaces/{workspaceId}/invoice-summaries/{invoiceId}",
    method = "get",
    headers = headers,
    params = params,
    query = query)
