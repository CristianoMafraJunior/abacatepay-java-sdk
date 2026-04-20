package com.abacatepay.model.v2.coupon;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CouponListQuery {
    private String after;
    private String before;
    private Integer limit;
    private String id;
    private CouponStatus status;

    public static CouponListQuery empty() {
        return CouponListQuery.builder().build();
    }
}
