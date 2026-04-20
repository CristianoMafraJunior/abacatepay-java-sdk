package com.abacatepay.model.v2.store;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class StoreBalance {
    private Long available;
    private Long pending;
    private Long blocked;
}
