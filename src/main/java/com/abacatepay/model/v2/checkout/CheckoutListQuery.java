package com.abacatepay.model.v2.checkout;

import lombok.Builder;
import lombok.Data;

/**
 * Parâmetros de consulta para {@code GET /checkouts/list} (cursor e filtros).
 */
@Data
@Builder
public class CheckoutListQuery {
    private String after;
    private String before;
    private Integer limit;
    private String id;
    private String externalId;
    private CheckoutStatus status;
    private String email;
    private String taxId;

    public static CheckoutListQuery empty() {
        return CheckoutListQuery.builder().build();
    }
}
