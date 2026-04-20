package com.abacatepay.model.v2.webhook;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.time.OffsetDateTime;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Webhook {
    private String id;
    private String name;
    private String endpoint;
    private List<String> events;
    private Boolean devMode;
    private Boolean v2;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
