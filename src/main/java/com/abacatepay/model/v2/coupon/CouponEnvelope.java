package com.abacatepay.model.v2.coupon;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CouponEnvelope {
    private CouponResponse data;
    private Boolean success;
    private String error;

    public CouponEnvelope(String error) {
        this.error = error;
        this.success = Boolean.FALSE;
    }
}
