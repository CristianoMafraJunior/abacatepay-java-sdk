package com.abacatepay.model.v2.coupon;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateCouponRequest {
    private String code;
    private String notes;
    private Long maxRedeems;
    private DiscountKind discountKind;
    private Long discount;
    private Map<String, Object> metadata;
}
