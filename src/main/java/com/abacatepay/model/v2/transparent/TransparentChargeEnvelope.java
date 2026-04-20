package com.abacatepay.model.v2.transparent;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TransparentChargeEnvelope {
    private TransparentCharge data;
    private Boolean success;
    private String error;

    public TransparentChargeEnvelope(String error) {
        this.error = error;
        this.success = Boolean.FALSE;
    }
}
