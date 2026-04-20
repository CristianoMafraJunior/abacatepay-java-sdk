package com.abacatepay.model.v2.publicmrr;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class TransactionDayStats {
    private Long amount;
    private Integer count;
}
