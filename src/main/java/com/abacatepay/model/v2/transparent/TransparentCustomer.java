package com.abacatepay.model.v2.transparent;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TransparentCustomer {
    private String name;
    private String taxId;
    private String email;
    private String cellphone;
}
