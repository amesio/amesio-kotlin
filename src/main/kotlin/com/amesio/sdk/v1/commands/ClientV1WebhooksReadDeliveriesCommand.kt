// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * List the delivery history of a webhook subscription (paginated).
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.webhooks.listWebhookDeliveries
 */
class ClientV1WebhooksReadDeliveriesCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/integrations/webhooks/{webhookId}/deliveries",
    method = "get",
    headers = headers,
    params = params,
    query = query)
