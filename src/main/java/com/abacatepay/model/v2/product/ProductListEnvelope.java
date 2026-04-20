package com.abacatepay.model.v2.product;

import com.abacatepay.model.v2.PaginationCursor;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductListEnvelope {
    private List<Product> data;
    private Boolean success;
    private String error;
    private PaginationCursor pagination;

    public ProductListEnvelope(String error) {
        this.error = error;
        this.success = Boolean.FALSE;
    }
}
