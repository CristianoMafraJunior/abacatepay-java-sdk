package com.abacatepay.model.v2.webhook;

import lombok.Builder;
import lombok.Data;
import lombok.Singular;

import java.util.List;

@Data
@Builder
public class WebhookCreateRequest {
    private String name;
    private String endpoint;
    private String secret;

    @Singular("event")
    private List<String> events;
}
