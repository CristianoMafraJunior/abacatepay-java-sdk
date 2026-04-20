package com.abacatepay.model.v2.webhook;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WebhookEnvelope {
    private Webhook data;
    private Boolean success;
    private String error;

    public WebhookEnvelope(String error) {
        this.error = error;
        this.success = Boolean.FALSE;
    }
}
