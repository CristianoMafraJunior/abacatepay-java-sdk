package com.abacatepay.model.v2.payout;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PayoutEnvelope {
    private PayoutTransaction data;
    private Boolean success;
    private String error;

    public PayoutEnvelope(String error) {
        this.error = error;
        this.success = Boolean.FALSE;
    }
}
