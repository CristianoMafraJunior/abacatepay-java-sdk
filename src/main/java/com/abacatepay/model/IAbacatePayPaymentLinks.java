package com.abacatepay.model;

import com.abacatepay.model.v2.checkout.CheckoutEnvelope;
import com.abacatepay.model.v2.checkout.CheckoutListEnvelope;
import com.abacatepay.model.v2.checkout.CheckoutListQuery;
import com.abacatepay.model.v2.checkout.CreateCheckoutRequest;

public interface IAbacatePayPaymentLinks {

    CheckoutEnvelope create(CreateCheckoutRequest data);

    CheckoutListEnvelope list(CheckoutListQuery query);

    CheckoutEnvelope get(String id);
}
