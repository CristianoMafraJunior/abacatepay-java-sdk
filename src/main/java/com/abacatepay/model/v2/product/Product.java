package com.abacatepay.model.v2.product;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Product {
    private String id;
    private String externalId;
    private String name;
    private String description;
    private String imageUrl;
    private Long price;
    private Boolean devMode;
    private String currency;
    private ProductStatus status;
    private ProductCycle cycle;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
