package com.abacatepay.model.v2.payout;

import com.abacatepay.model.v2.PaginationCursor;
import com.abacatepay.model.v2.transaction.Transaction;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PayoutListEnvelope {
    private List<Transaction> data;
    private Boolean success;
    private String error;
    private PaginationCursor pagination;

    public PayoutListEnvelope(String error) {
        this.error = error;
        this.success = Boolean.FALSE;
    }
}
