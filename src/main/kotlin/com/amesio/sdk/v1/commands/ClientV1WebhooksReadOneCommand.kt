// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Get a webhook subscription by ID.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.webhooks.getWebhookSubscription
 */
class ClientV1WebhooksReadOneCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/integrations/webhooks/{webhookId}",
    method = "get",
    headers = headers,
    params = params,
    query = query)
