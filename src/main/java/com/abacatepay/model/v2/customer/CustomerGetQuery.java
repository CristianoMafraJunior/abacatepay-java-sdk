package com.abacatepay.model.v2.customer;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerGetQuery {
    private String id;
}
