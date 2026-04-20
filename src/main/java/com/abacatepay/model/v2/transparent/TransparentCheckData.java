package com.abacatepay.model.v2.transparent;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class TransparentCheckData {
    private String id;
    private String status;
    private String expiresAt;
}
