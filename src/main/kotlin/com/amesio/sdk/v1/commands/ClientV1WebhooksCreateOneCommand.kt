// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Create a webhook subscription.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.webhooks.createWebhookSubscription
 */
class ClientV1WebhooksCreateOneCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null,
    body: String? = null) : Command(
    path = "/v1/integrations/webhooks",
    method = "post",
    headers = headers,
    params = params,
    query = query,
    body = body)
