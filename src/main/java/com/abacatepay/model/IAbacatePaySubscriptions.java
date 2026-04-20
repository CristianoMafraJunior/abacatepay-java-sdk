package com.abacatepay.model;

import com.abacatepay.model.v2.checkout.CheckoutEnvelope;
import com.abacatepay.model.v2.checkout.CheckoutListEnvelope;
import com.abacatepay.model.v2.checkout.CheckoutListQuery;
import com.abacatepay.model.v2.checkout.CreateCheckoutRequest;
import com.abacatepay.model.v2.subscription.SubscriptionCancelRequest;
import com.abacatepay.model.v2.subscription.SubscriptionEnvelope;

public interface IAbacatePaySubscriptions {

    CheckoutEnvelope create(CreateCheckoutRequest data);

    CheckoutListEnvelope list(CheckoutListQuery query);

    SubscriptionEnvelope cancel(SubscriptionCancelRequest data);
}
