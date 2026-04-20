package com.abacatepay.model.v2.customer;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CustomerEnvelope {
    private Customer data;
    private Boolean success;
    private String error;

    public CustomerEnvelope(String error) {
        this.error = error;
        this.success = Boolean.FALSE;
    }
}
