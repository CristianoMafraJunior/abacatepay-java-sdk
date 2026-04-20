package com.abacatepay.model.v2.checkout;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Checkout {
    private String id;
    private String externalId;
    private String url;
    /** Valor total em centavos. */
    private Long amount;
    private Long paidAmount;
    private List<CheckoutItem> items;
    private CheckoutStatus status;
    private List<String> coupons;
    private Boolean devMode;
    private String customerId;
    private String returnUrl;
    private String completionUrl;
    private String receiptUrl;
    private Map<String, Object> metadata;
    private CheckoutFrequency frequency;

    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
