package com.abacatepay.model;

public interface IAbacatePayV2 {

    IAbacatePayCheckouts checkouts();

    IAbacatePayPaymentLinks paymentLinks();

    IAbacatePayCustomers customers();

    IAbacatePayProducts products();

    IAbacatePayCoupons coupons();

    IAbacatePayTransparents transparents();

    IAbacatePayPayouts payouts();

    IAbacatePayPix pix();

    IAbacatePaySubscriptions subscriptions();

    IAbacatePayStore store();

    IAbacatePayPublicMrr publicMrr();

    IAbacatePayWebhooks webhooks();
}
