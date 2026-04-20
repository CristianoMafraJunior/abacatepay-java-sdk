package com.abacatepay.model.v2.publicmrr;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RevenueEnvelope {
    private RevenueData data;
    private Boolean success;
    private String error;

    public RevenueEnvelope(String error) {
        this.error = error;
        this.success = Boolean.FALSE;
    }
}
