package com.abacatepay.model.v2.subscription;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Subscription {
    private String id;
    private String name;
    private String description;
    private Long amount;
    private String currency;
    private String method;
    private SubscriptionStatus status;
    private String customerId;
    private Boolean devMode;
    private JsonNode events;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
