package com.abacatepay.model.v2.product;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateProductRequest {
    private String externalId;
    private String name;
    private Long price;
    private String currency;
    private String description;
    private String imageUrl;
    private ProductCycle cycle;
}
