package com.abacatepay.model.v2.publicmrr;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MerchantInfoEnvelope {
    private MerchantInfo data;
    private Boolean success;
    private String error;

    public MerchantInfoEnvelope(String error) {
        this.error = error;
        this.success = Boolean.FALSE;
    }
}
