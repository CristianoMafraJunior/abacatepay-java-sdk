package com.abacatepay.model.v2.pix;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PixTransactionEnvelope {
    private PixTransaction data;
    private Boolean success;
    private String error;

    public PixTransactionEnvelope(String error) {
        this.error = error;
        this.success = Boolean.FALSE;
    }
}
