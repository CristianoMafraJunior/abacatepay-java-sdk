package com.abacatepay.model.v2.transparent;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateTransparentRequest {
    private TransparentMethod method;
    private TransparentChargeData data;
}
