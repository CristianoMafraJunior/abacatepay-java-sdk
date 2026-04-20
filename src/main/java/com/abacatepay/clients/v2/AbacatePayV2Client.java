package com.abacatepay.clients.v2;

import com.abacatepay.model.v2.checkout.CheckoutEnvelope;
import com.abacatepay.model.v2.checkout.CheckoutListEnvelope;
import com.abacatepay.model.v2.checkout.CheckoutListQuery;
import com.abacatepay.model.v2.checkout.CreateCheckoutRequest;
import com.abacatepay.model.v2.coupon.CouponEnvelope;
import com.abacatepay.model.v2.coupon.CouponGetQuery;
import com.abacatepay.model.v2.coupon.CouponListEnvelope;
import com.abacatepay.model.v2.coupon.CouponListQuery;
import com.abacatepay.model.v2.coupon.CreateCouponRequest;
import com.abacatepay.model.v2.customer.CreateCustomerRequest;
import com.abacatepay.model.v2.customer.CustomerEnvelope;
import com.abacatepay.model.v2.customer.CustomerGetQuery;
import com.abacatepay.model.v2.customer.CustomerListEnvelope;
import com.abacatepay.model.v2.customer.CustomerListQuery;
import com.abacatepay.model.v2.payout.CreatePayoutRequest;
import com.abacatepay.model.v2.payout.PayoutEnvelope;
import com.abacatepay.model.v2.payout.PayoutListEnvelope;
import com.abacatepay.model.v2.payout.PayoutListQuery;
import com.abacatepay.model.v2.pix.PixGetQuery;
import com.abacatepay.model.v2.pix.PixListQuery;
import com.abacatepay.model.v2.pix.PixSendRequest;
import com.abacatepay.model.v2.pix.PixTransactionEnvelope;
import com.abacatepay.model.v2.pix.PixTransactionListEnvelope;
import com.abacatepay.model.v2.product.CreateProductRequest;
import com.abacatepay.model.v2.product.ProductEnvelope;
import com.abacatepay.model.v2.product.ProductGetQuery;
import com.abacatepay.model.v2.product.ProductListEnvelope;
import com.abacatepay.model.v2.product.ProductListQuery;
import com.abacatepay.model.v2.publicmrr.MerchantInfoEnvelope;
import com.abacatepay.model.v2.publicmrr.MrrEnvelope;
import com.abacatepay.model.v2.publicmrr.PublicMrrRevenueQuery;
import com.abacatepay.model.v2.publicmrr.RevenueEnvelope;
import com.abacatepay.model.v2.store.StoreEnvelope;
import com.abacatepay.model.v2.subscription.SubscriptionCancelRequest;
import com.abacatepay.model.v2.subscription.SubscriptionEnvelope;
import com.abacatepay.model.v2.transparent.CreateTransparentRequest;
import com.abacatepay.model.v2.transparent.PixQRCodeEnvelope;
import com.abacatepay.model.v2.transparent.PixQRCodeListEnvelope;
import com.abacatepay.model.v2.transparent.SimulateTransparentPaymentRequest;
import com.abacatepay.model.v2.transparent.TransparentChargeEnvelope;
import com.abacatepay.model.v2.transparent.TransparentCheckEnvelope;
import com.abacatepay.model.v2.transparent.TransparentListQuery;
import com.abacatepay.model.v2.webhook.WebhookCreateRequest;
import com.abacatepay.model.v2.webhook.WebhookDeleteRequest;
import com.abacatepay.model.v2.webhook.WebhookEnvelope;
import com.abacatepay.model.v2.webhook.WebhookListEnvelope;
import com.abacatepay.model.v2.webhook.WebhookListQuery;
import feign.Param;
import feign.QueryMap;
import feign.RequestLine;

public interface AbacatePayV2Client {

    @RequestLine("POST /checkouts/create")
    CheckoutEnvelope createCheckout(CreateCheckoutRequest body);

    @RequestLine("GET /checkouts/list")
    CheckoutListEnvelope listCheckouts(@QueryMap CheckoutListQuery query);

    @RequestLine("GET /checkouts/get?id={id}")
    CheckoutEnvelope getCheckout(@Param("id") String id);

    @RequestLine("POST /payment-links/create")
    CheckoutEnvelope createPaymentLink(CreateCheckoutRequest body);

    @RequestLine("GET /payment-links/list")
    CheckoutListEnvelope listPaymentLinks(@QueryMap CheckoutListQuery query);

    @RequestLine("GET /payment-links/get?id={id}")
    CheckoutEnvelope getPaymentLink(@Param("id") String id);

    @RequestLine("POST /customers/create")
    CustomerEnvelope createCustomer(CreateCustomerRequest body);

    @RequestLine("GET /customers/list")
    CustomerListEnvelope listCustomers(@QueryMap CustomerListQuery query);

    @RequestLine("GET /customers/get")
    CustomerEnvelope getCustomer(@QueryMap CustomerGetQuery query);

    @RequestLine("POST /customers/delete?id={id}")
    CustomerEnvelope deleteCustomer(@Param("id") String id);

    @RequestLine("POST /coupons/create")
    CouponEnvelope createCoupon(CreateCouponRequest body);

    @RequestLine("GET /coupons/list")
    CouponListEnvelope listCoupons(@QueryMap CouponListQuery query);

    @RequestLine("GET /coupons/get")
    CouponEnvelope getCoupon(@QueryMap CouponGetQuery query);

    @RequestLine("POST /coupons/delete?id={id}")
    CouponEnvelope deleteCoupon(@Param("id") String id);

    @RequestLine("POST /coupons/toggle?id={id}")
    CouponEnvelope toggleCoupon(@Param("id") String id);

    @RequestLine("POST /products/create")
    ProductEnvelope createProduct(CreateProductRequest body);

    @RequestLine("GET /products/list")
    ProductListEnvelope listProducts(@QueryMap ProductListQuery query);

    @RequestLine("GET /products/get")
    ProductEnvelope getProduct(@QueryMap ProductGetQuery query);

    @RequestLine("POST /products/delete?id={id}")
    ProductEnvelope deleteProduct(@Param("id") String id);

    @RequestLine("POST /transparents/create")
    TransparentChargeEnvelope createTransparent(CreateTransparentRequest body);

    @RequestLine("GET /transparents/check?id={id}")
    TransparentCheckEnvelope checkTransparent(@Param("id") String id);

    @RequestLine("POST /transparents/simulate-payment?id={id}")
    PixQRCodeEnvelope simulateTransparentPayment(
            @Param("id") String id,
            SimulateTransparentPaymentRequest body
    );

    @RequestLine("GET /transparents/list")
    PixQRCodeListEnvelope listTransparents(@QueryMap TransparentListQuery query);

    @RequestLine("POST /payouts/create")
    PayoutEnvelope createPayout(CreatePayoutRequest body);

    @RequestLine("GET /payouts/get?externalId={externalId}")
    PayoutEnvelope getPayout(@Param("externalId") String externalId);

    @RequestLine("GET /payouts/list")
    PayoutListEnvelope listPayouts(@QueryMap PayoutListQuery query);

    @RequestLine("POST /pix/send")
    PixTransactionEnvelope sendPix(PixSendRequest body);

    @RequestLine("GET /pix/get")
    PixTransactionEnvelope getPix(@QueryMap PixGetQuery query);

    @RequestLine("GET /pix/list")
    PixTransactionListEnvelope listPix(@QueryMap PixListQuery query);

    @RequestLine("POST /subscriptions/create")
    CheckoutEnvelope createSubscription(CreateCheckoutRequest body);

    @RequestLine("GET /subscriptions/list")
    CheckoutListEnvelope listSubscriptions(@QueryMap CheckoutListQuery query);

    @RequestLine("POST /subscriptions/cancel")
    SubscriptionEnvelope cancelSubscription(SubscriptionCancelRequest body);

    @RequestLine("GET /store/get")
    StoreEnvelope getStore();

    @RequestLine("GET /public-mrr/merchant-info")
    MerchantInfoEnvelope getPublicMrrMerchantInfo();

    @RequestLine("GET /public-mrr/mrr")
    MrrEnvelope getPublicMrr();

    @RequestLine("GET /public-mrr/revenue")
    RevenueEnvelope getPublicMrrRevenue(@QueryMap PublicMrrRevenueQuery query);

    @RequestLine("POST /webhooks/create")
    WebhookEnvelope createWebhook(WebhookCreateRequest body);

    @RequestLine("GET /webhooks/list")
    WebhookListEnvelope listWebhooks(@QueryMap WebhookListQuery query);

    @RequestLine("GET /webhooks/get?id={id}")
    WebhookEnvelope getWebhook(@Param("id") String id);

    @RequestLine("POST /webhooks/delete")
    WebhookEnvelope deleteWebhook(WebhookDeleteRequest body);
}
