package com.abacatepay.model.v2.payout;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PayoutListQuery {
    private String after;
    private String before;
    private Integer limit;
    private String id;
    private String externalId;
    private String status;

    public static PayoutListQuery empty() {
        return PayoutListQuery.builder().build();
    }
}
