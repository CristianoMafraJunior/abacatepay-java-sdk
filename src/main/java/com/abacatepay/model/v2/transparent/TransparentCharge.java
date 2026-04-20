package com.abacatepay.model.v2.transparent;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.Map;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class TransparentCharge {
    private String id;
    private Long amount;
    private String status;
    private Boolean devMode;
    private String brCode;
    private String brCodeBase64;
    private String barCode;
    private String url;
    private Long platformFee;
    private String expiresAt;
    private String createdAt;
    private String updatedAt;
    private Map<String, Object> metadata;
}
