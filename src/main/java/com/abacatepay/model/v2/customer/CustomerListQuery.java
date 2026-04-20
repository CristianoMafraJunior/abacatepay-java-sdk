package com.abacatepay.model.v2.customer;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerListQuery {
    private String after;
    private String before;
    private Integer limit;
    private String id;
    private String email;
    private String taxId;

    public static CustomerListQuery empty() {
        return CustomerListQuery.builder().build();
    }
}
