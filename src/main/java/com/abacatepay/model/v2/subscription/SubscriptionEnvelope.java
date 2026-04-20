package com.abacatepay.model.v2.subscription;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SubscriptionEnvelope {
    private Subscription data;
    private Boolean success;
    private String error;

    public SubscriptionEnvelope(String error) {
        this.error = error;
        this.success = Boolean.FALSE;
    }
}
