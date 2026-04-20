package com.abacatepay;

import com.abacatepay.clients.factories.AbacatePayClientFactory;
import com.abacatepay.clients.v2.AbacatePayV2Client;
import com.abacatepay.model.IAbacatePayCheckouts;
import com.abacatepay.model.IAbacatePayCoupons;
import com.abacatepay.model.IAbacatePayCustomers;
import com.abacatepay.model.IAbacatePayPaymentLinks;
import com.abacatepay.model.IAbacatePayPayouts;
import com.abacatepay.model.IAbacatePayPix;
import com.abacatepay.model.IAbacatePayProducts;
import com.abacatepay.model.IAbacatePayPublicMrr;
import com.abacatepay.model.IAbacatePayStore;
import com.abacatepay.model.IAbacatePaySubscriptions;
import com.abacatepay.model.IAbacatePayTransparents;
import com.abacatepay.model.IAbacatePayV2;
import com.abacatepay.model.IAbacatePayWebhooks;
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
import com.abacatepay.util.V2Feign;
import feign.RequestInterceptor;

public class AbacatePayV2 implements IAbacatePayV2 {

    public static final String API_BASE_URL = "https://api.abacatepay.com/v2";

    private final AbacatePayV2Client client;
    private final String apiKey;
    private final String userAgent;

    public AbacatePayV2(String apiKey) {
        this(apiKey, API_BASE_URL);
    }

    public AbacatePayV2(String apiKey, String baseUrl) {
        this.apiKey = apiKey;
        this.userAgent = "Java SDK (2.0.0)";
        this.client = AbacatePayClientFactory.createClient(
                AbacatePayV2Client.class,
                baseUrl,
                requestInterceptor()
        );
    }

    private RequestInterceptor requestInterceptor() {
        return template -> {
            if (apiKey == null || apiKey.isEmpty()) {
                throw new IllegalArgumentException("API key not provided");
            }

            template.header("Authorization", "Bearer " + apiKey);
            template.header("Content-Type", "application/json");
            template.header("User-Agent", userAgent);
        };
    }

    @Override
    public IAbacatePayCheckouts checkouts() {
        return new IAbacatePayCheckouts() {

            @Override
            public CheckoutEnvelope create(CreateCheckoutRequest data) {
                return V2Feign.call(() -> client.createCheckout(data), CheckoutEnvelope::new);
            }

            @Override
            public CheckoutListEnvelope list(CheckoutListQuery query) {
                CheckoutListQuery q = query != null ? query : CheckoutListQuery.empty();
                return V2Feign.call(() -> client.listCheckouts(q), CheckoutListEnvelope::new);
            }

            @Override
            public CheckoutEnvelope get(String id) {
                return V2Feign.call(() -> client.getCheckout(id), CheckoutEnvelope::new);
            }
        };
    }

    @Override
    public IAbacatePayPaymentLinks paymentLinks() {
        return new IAbacatePayPaymentLinks() {

            @Override
            public CheckoutEnvelope create(CreateCheckoutRequest data) {
                return V2Feign.call(() -> client.createPaymentLink(data), CheckoutEnvelope::new);
            }

            @Override
            public CheckoutListEnvelope list(CheckoutListQuery query) {
                CheckoutListQuery q = query != null ? query : CheckoutListQuery.empty();
                return V2Feign.call(() -> client.listPaymentLinks(q), CheckoutListEnvelope::new);
            }

            @Override
            public CheckoutEnvelope get(String id) {
                return V2Feign.call(() -> client.getPaymentLink(id), CheckoutEnvelope::new);
            }
        };
    }

    @Override
    public IAbacatePayCustomers customers() {
        return new IAbacatePayCustomers() {

            @Override
            public CustomerEnvelope create(CreateCustomerRequest data) {
                return V2Feign.call(() -> client.createCustomer(data), CustomerEnvelope::new);
            }

            @Override
            public CustomerListEnvelope list(CustomerListQuery query) {
                CustomerListQuery q = query != null ? query : CustomerListQuery.empty();
                return V2Feign.call(() -> client.listCustomers(q), CustomerListEnvelope::new);
            }

            @Override
            public CustomerEnvelope get(CustomerGetQuery query) {
                CustomerGetQuery q = query != null ? query : CustomerGetQuery.builder().build();
                return V2Feign.call(() -> client.getCustomer(q), CustomerEnvelope::new);
            }

            @Override
            public CustomerEnvelope delete(String id) {
                return V2Feign.call(() -> client.deleteCustomer(id), CustomerEnvelope::new);
            }
        };
    }

    @Override
    public IAbacatePayProducts products() {
        return new IAbacatePayProducts() {

            @Override
            public ProductEnvelope create(CreateProductRequest data) {
                return V2Feign.call(() -> client.createProduct(data), ProductEnvelope::new);
            }

            @Override
            public ProductListEnvelope list(ProductListQuery query) {
                ProductListQuery q = query != null ? query : ProductListQuery.empty();
                return V2Feign.call(() -> client.listProducts(q), ProductListEnvelope::new);
            }

            @Override
            public ProductEnvelope get(ProductGetQuery query) {
                ProductGetQuery q = query != null ? query : ProductGetQuery.builder().build();
                return V2Feign.call(() -> client.getProduct(q), ProductEnvelope::new);
            }

            @Override
            public ProductEnvelope delete(String id) {
                return V2Feign.call(() -> client.deleteProduct(id), ProductEnvelope::new);
            }
        };
    }

    @Override
    public IAbacatePayCoupons coupons() {
        return new IAbacatePayCoupons() {

            @Override
            public CouponEnvelope create(CreateCouponRequest data) {
                return V2Feign.call(() -> client.createCoupon(data), CouponEnvelope::new);
            }

            @Override
            public CouponListEnvelope list(CouponListQuery query) {
                CouponListQuery q = query != null ? query : CouponListQuery.empty();
                return V2Feign.call(() -> client.listCoupons(q), CouponListEnvelope::new);
            }

            @Override
            public CouponEnvelope get(CouponGetQuery query) {
                CouponGetQuery q = query != null ? query : CouponGetQuery.builder().build();
                return V2Feign.call(() -> client.getCoupon(q), CouponEnvelope::new);
            }

            @Override
            public CouponEnvelope delete(String id) {
                return V2Feign.call(() -> client.deleteCoupon(id), CouponEnvelope::new);
            }

            @Override
            public CouponEnvelope toggle(String id) {
                return V2Feign.call(() -> client.toggleCoupon(id), CouponEnvelope::new);
            }
        };
    }

    @Override
    public IAbacatePayTransparents transparents() {
        return new IAbacatePayTransparents() {

            @Override
            public TransparentChargeEnvelope create(CreateTransparentRequest data) {
                return V2Feign.call(() -> client.createTransparent(data), TransparentChargeEnvelope::new);
            }

            @Override
            public TransparentCheckEnvelope check(String id) {
                return V2Feign.call(() -> client.checkTransparent(id), TransparentCheckEnvelope::new);
            }

            @Override
            public PixQRCodeEnvelope simulatePayment(String id, SimulateTransparentPaymentRequest body) {
                SimulateTransparentPaymentRequest b =
                        body != null ? body : SimulateTransparentPaymentRequest.builder().build();
                return V2Feign.call(
                        () -> client.simulateTransparentPayment(id, b),
                        PixQRCodeEnvelope::new
                );
            }

            @Override
            public PixQRCodeListEnvelope list(TransparentListQuery query) {
                TransparentListQuery q = query != null ? query : TransparentListQuery.empty();
                return V2Feign.call(() -> client.listTransparents(q), PixQRCodeListEnvelope::new);
            }
        };
    }

    @Override
    public IAbacatePayPayouts payouts() {
        return new IAbacatePayPayouts() {

            @Override
            public PayoutEnvelope create(CreatePayoutRequest data) {
                return V2Feign.call(() -> client.createPayout(data), PayoutEnvelope::new);
            }

            @Override
            public PayoutEnvelope get(String externalId) {
                return V2Feign.call(() -> client.getPayout(externalId), PayoutEnvelope::new);
            }

            @Override
            public PayoutListEnvelope list(PayoutListQuery query) {
                PayoutListQuery q = query != null ? query : PayoutListQuery.empty();
                return V2Feign.call(() -> client.listPayouts(q), PayoutListEnvelope::new);
            }
        };
    }

    @Override
    public IAbacatePayPix pix() {
        return new IAbacatePayPix() {

            @Override
            public PixTransactionEnvelope send(PixSendRequest data) {
                return V2Feign.call(() -> client.sendPix(data), PixTransactionEnvelope::new);
            }

            @Override
            public PixTransactionEnvelope get(PixGetQuery query) {
                PixGetQuery q = query != null ? query : PixGetQuery.builder().build();
                return V2Feign.call(() -> client.getPix(q), PixTransactionEnvelope::new);
            }

            @Override
            public PixTransactionListEnvelope list(PixListQuery query) {
                PixListQuery q = query != null ? query : PixListQuery.empty();
                return V2Feign.call(() -> client.listPix(q), PixTransactionListEnvelope::new);
            }
        };
    }

    @Override
    public IAbacatePaySubscriptions subscriptions() {
        return new IAbacatePaySubscriptions() {

            @Override
            public CheckoutEnvelope create(CreateCheckoutRequest data) {
                return V2Feign.call(() -> client.createSubscription(data), CheckoutEnvelope::new);
            }

            @Override
            public CheckoutListEnvelope list(CheckoutListQuery query) {
                CheckoutListQuery q = query != null ? query : CheckoutListQuery.empty();
                return V2Feign.call(() -> client.listSubscriptions(q), CheckoutListEnvelope::new);
            }

            @Override
            public SubscriptionEnvelope cancel(SubscriptionCancelRequest data) {
                return V2Feign.call(() -> client.cancelSubscription(data), SubscriptionEnvelope::new);
            }
        };
    }

    @Override
    public IAbacatePayStore store() {
        return () -> V2Feign.call(client::getStore, StoreEnvelope::new);
    }

    @Override
    public IAbacatePayPublicMrr publicMrr() {
        return new IAbacatePayPublicMrr() {

            @Override
            public MerchantInfoEnvelope merchantInfo() {
                return V2Feign.call(client::getPublicMrrMerchantInfo, MerchantInfoEnvelope::new);
            }

            @Override
            public MrrEnvelope mrr() {
                return V2Feign.call(client::getPublicMrr, MrrEnvelope::new);
            }

            @Override
            public RevenueEnvelope revenue(PublicMrrRevenueQuery query) {
                PublicMrrRevenueQuery q = query != null ? query : PublicMrrRevenueQuery.builder().build();
                return V2Feign.call(() -> client.getPublicMrrRevenue(q), RevenueEnvelope::new);
            }
        };
    }

    @Override
    public IAbacatePayWebhooks webhooks() {
        return new IAbacatePayWebhooks() {

            @Override
            public WebhookEnvelope create(WebhookCreateRequest data) {
                return V2Feign.call(() -> client.createWebhook(data), WebhookEnvelope::new);
            }

            @Override
            public WebhookListEnvelope list(WebhookListQuery query) {
                WebhookListQuery q = query != null ? query : WebhookListQuery.empty();
                return V2Feign.call(() -> client.listWebhooks(q), WebhookListEnvelope::new);
            }

            @Override
            public WebhookEnvelope get(String id) {
                return V2Feign.call(() -> client.getWebhook(id), WebhookEnvelope::new);
            }

            @Override
            public WebhookEnvelope delete(WebhookDeleteRequest data) {
                return V2Feign.call(() -> client.deleteWebhook(data), WebhookEnvelope::new);
            }
        };
    }
}
