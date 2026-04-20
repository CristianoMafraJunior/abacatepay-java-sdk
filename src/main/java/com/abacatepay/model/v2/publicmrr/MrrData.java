package com.abacatepay.model.v2.publicmrr;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class MrrData {
    private Long mrr;
    private Integer totalActiveSubscriptions;
}
