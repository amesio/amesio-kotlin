// Copyright (c) Amesio <support@amesio.com>

package com.amesio.sdk.v1.commands

import com.amesio.sdk.v1.Command

/**
 * List all webhook subscriptions.
 *
 * See: https://amesio.com/business/docs/api/operation/client.v1.webhooks.listWebhookSubscriptions
 */
class ClientV1WebhooksReadManyCommand(
    headers: Map<String, String>,
    params: Map<String, String>,
    query: Map<String, Any>? = null) : Command(
    path = "/v1/integrations/webhooks",
    method = "get",
    headers = headers,
    params = params,
    query = query)
