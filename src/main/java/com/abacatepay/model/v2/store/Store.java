package com.abacatepay.model.v2.store;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Store {
    private String id;
    private String name;
    private StoreBalance balance;
}
