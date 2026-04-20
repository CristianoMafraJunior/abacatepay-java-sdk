package com.abacatepay.model;

import com.abacatepay.model.v2.webhook.WebhookCreateRequest;
import com.abacatepay.model.v2.webhook.WebhookDeleteRequest;
import com.abacatepay.model.v2.webhook.WebhookEnvelope;
import com.abacatepay.model.v2.webhook.WebhookListEnvelope;
import com.abacatepay.model.v2.webhook.WebhookListQuery;

public interface IAbacatePayWebhooks {

    WebhookEnvelope create(WebhookCreateRequest data);

    WebhookListEnvelope list(WebhookListQuery query);

    WebhookEnvelope get(String id);

    WebhookEnvelope delete(WebhookDeleteRequest data);
}
