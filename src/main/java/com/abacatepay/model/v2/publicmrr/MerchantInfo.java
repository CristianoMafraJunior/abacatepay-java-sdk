package com.abacatepay.model.v2.publicmrr;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class MerchantInfo {
    private String id;
    private String name;
    private String website;
    private OffsetDateTime createdAt;
}
