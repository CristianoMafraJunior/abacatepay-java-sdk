package com.abacatepay.model.v2.transparent;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TransparentChargeData {
    private Long amount;
    private Long expiresIn;
    private String description;
    private TransparentCustomer customer;
    private String externalId;
    private Map<String, Object> metadata;
}
