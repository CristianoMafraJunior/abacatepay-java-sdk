package com.abacatepay.model.v2.customer;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.Map;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Customer {
    private String id;
    private Boolean devMode;
    private String name;
    private String cellphone;
    private String email;
    private String taxId;
    private String country;
    private String zipCode;
    private Map<String, Object> metadata;
}
