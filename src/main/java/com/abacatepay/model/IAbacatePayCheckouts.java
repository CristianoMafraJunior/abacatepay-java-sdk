package com.abacatepay.model;

import com.abacatepay.model.v2.checkout.CheckoutEnvelope;
import com.abacatepay.model.v2.checkout.CheckoutListEnvelope;
import com.abacatepay.model.v2.checkout.CheckoutListQuery;
import com.abacatepay.model.v2.checkout.CreateCheckoutRequest;

public interface IAbacatePayCheckouts {

    CheckoutEnvelope create(CreateCheckoutRequest data);

    /**
     * Lista checkouts com filtros e paginação por cursor.
     *
     * @param query filtros; use {@link CheckoutListQuery#empty()} para listar sem filtros.
     */
    CheckoutListEnvelope list(CheckoutListQuery query);

    CheckoutEnvelope get(String id);
}
