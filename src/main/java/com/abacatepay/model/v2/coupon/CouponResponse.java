package com.abacatepay.model.v2.coupon;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.time.OffsetDateTime;
import java.util.Map;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class CouponResponse {
    private String id;
    private String notes;
    private Integer maxRedeems;
    private Integer redeemsCount;
    private DiscountKind discountKind;
    private Long discount;
    private Boolean devMode;
    private CouponStatus status;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private Map<String, Object> metadata;
}
