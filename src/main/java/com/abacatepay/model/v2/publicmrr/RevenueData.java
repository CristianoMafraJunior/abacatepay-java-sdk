package com.abacatepay.model.v2.publicmrr;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.Map;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class RevenueData {
    private Long totalRevenue;
    private Integer totalTransactions;
    private Map<String, TransactionDayStats> transactionsPerDay;
}
