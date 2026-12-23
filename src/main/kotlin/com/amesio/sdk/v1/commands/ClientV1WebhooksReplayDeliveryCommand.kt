// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Send a past delivery to the subscription again.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.webhooks.replayWebhookDelivery
 */
class ClientV1WebhooksReplayDeliveryCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/integrations/webhooks/{webhookId}/deliveries/{deliveryId}/replay",
    method = "post",
    headers = headers,
    params = params,
    query = query)
