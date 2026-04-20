package com.abacatepay.model.v2.pix;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PixSendRequest {
    private Long amount;
    private String externalId;
    private String description;
    private PixDestination pix;
}
