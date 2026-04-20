package com.abacatepay.model.v2.checkout;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CheckoutEnvelope {
    private Checkout data;
    private Boolean success;
    private String error;

    public CheckoutEnvelope(String error) {
        this.error = error;
        this.success = Boolean.FALSE;
    }
}
