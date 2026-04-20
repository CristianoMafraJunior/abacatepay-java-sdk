package com.abacatepay.model.v2.product;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductListQuery {
    private String after;
    private String before;
    private Integer limit;
    private String id;
    private String externalId;
    private ProductStatus status;

    public static ProductListQuery empty() {
        return ProductListQuery.builder().build();
    }
}
