package com.abacatepay.model.v2.store;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class StoreEnvelope {
    private Store data;
    private Boolean success;
    private String error;

    public StoreEnvelope(String error) {
        this.error = error;
        this.success = Boolean.FALSE;
    }
}
