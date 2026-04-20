package com.abacatepay.model.v2.transaction;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Transaction {
    private String id;
    private String status;
    private Boolean devMode;
    private String receiptUrl;
    private String kind;
    private Long amount;
    private Long platformFee;
    private String externalId;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
