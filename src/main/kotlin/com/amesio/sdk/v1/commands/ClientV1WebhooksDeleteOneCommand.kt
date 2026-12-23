// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Delete a webhook subscription.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.webhooks.deleteWebhookSubscription
 */
class ClientV1WebhooksDeleteOneCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/integrations/webhooks/{webhookId}",
    method = "delete",
    headers = headers,
    params = params,
    query = query)
