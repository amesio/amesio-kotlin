// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * Send a test delivery to a webhook subscription.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.webhooks.testWebhookSubscription
 */
class ClientV1WebhooksTestOneCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/integrations/webhooks/{webhookId}/test",
    method = "post",
    headers = headers,
    params = params,
    query = query)
