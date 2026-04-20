package com.abacatepay.model.v2.product;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductEnvelope {
    private Product data;
    private Boolean success;
    private String error;

    public ProductEnvelope(String error) {
        this.error = error;
        this.success = Boolean.FALSE;
    }
}
