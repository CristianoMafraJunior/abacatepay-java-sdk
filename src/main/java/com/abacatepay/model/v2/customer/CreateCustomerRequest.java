package com.abacatepay.model.v2.customer;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateCustomerRequest {
    private String email;
    private String name;
    private String cellphone;
    private String taxId;
    private String zipCode;
    private Map<String, Object> metadata;
}
