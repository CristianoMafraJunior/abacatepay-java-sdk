package com.abacatepay.model.v2.publicmrr;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PublicMrrRevenueQuery {
    private String startDate;
    private String endDate;
}
