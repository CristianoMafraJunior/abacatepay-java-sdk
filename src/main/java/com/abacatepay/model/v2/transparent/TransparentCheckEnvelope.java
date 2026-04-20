package com.abacatepay.model.v2.transparent;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TransparentCheckEnvelope {
    private TransparentCheckData data;
    private Boolean success;
    private String error;

    public TransparentCheckEnvelope(String error) {
        this.error = error;
        this.success = Boolean.FALSE;
    }
}
