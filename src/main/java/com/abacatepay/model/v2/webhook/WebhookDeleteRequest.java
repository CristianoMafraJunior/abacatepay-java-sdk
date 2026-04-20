package com.abacatepay.model.v2.webhook;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WebhookDeleteRequest {
    private String id;
}
