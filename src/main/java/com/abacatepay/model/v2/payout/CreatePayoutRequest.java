package com.abacatepay.model.v2.payout;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreatePayoutRequest {
    private Long amount;
    private String externalId;
    private String description;
}
