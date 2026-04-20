package com.abacatepay.model.v2.pix;

import com.abacatepay.model.v2.PaginationCursor;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PixTransactionListEnvelope {
    private List<PixTransaction> data;
    private Boolean success;
    private String error;
    private PaginationCursor pagination;

    public PixTransactionListEnvelope(String error) {
        this.error = error;
        this.success = Boolean.FALSE;
    }
}
