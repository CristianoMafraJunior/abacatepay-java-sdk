package com.abacatepay.model.v2.product;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductGetQuery {
    private String id;
    private String externalId;
}
