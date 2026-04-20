package com.abacatepay.model.v2.transparent;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.Map;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PixQRCode {
    private String id;
    private Long amount;
    private String status;
    private Boolean devMode;
    private String brCode;
    private String brCodeBase64;
    private Long platformFee;
    private String createdAt;
    private String updatedAt;
    private String expiresAt;
    private Map<String, Object> metadata;
}
