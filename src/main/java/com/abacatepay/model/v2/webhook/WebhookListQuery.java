package com.abacatepay.model.v2.webhook;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WebhookListQuery {
    private String search;
    private String after;
    private String before;
    private Integer limit;
    private String id;

    public static WebhookListQuery empty() {
        return WebhookListQuery.builder().build();
    }
}
