package com.abacatepay;

import com.abacatepay.clients.v2.AbacatePayV2Client;
import com.abacatepay.model.v2.checkout.CheckoutEnvelope;
import com.abacatepay.model.v2.checkout.CheckoutListEnvelope;
import com.abacatepay.model.v2.checkout.CheckoutListQuery;
import com.abacatepay.model.v2.checkout.CreateCheckoutRequest;
import com.abacatepay.model.v2.customer.CreateCustomerRequest;
import com.abacatepay.model.v2.customer.CustomerEnvelope;
import com.abacatepay.model.v2.customer.CustomerListEnvelope;
import com.abacatepay.model.v2.customer.CustomerListQuery;
import com.abacatepay.model.v2.publicmrr.MrrEnvelope;
import com.abacatepay.model.v2.store.StoreEnvelope;
import com.abacatepay.model.v2.webhook.WebhookCreateRequest;
import com.abacatepay.model.v2.webhook.WebhookListEnvelope;
import com.abacatepay.model.v2.webhook.WebhookListQuery;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.lang.reflect.Field;

import static org.mockito.Mockito.*;

class AbacatePayV2Test {

    @Mock
    private AbacatePayV2Client v2Client;

    private AbacatePayV2 abacatePayV2;

    @BeforeEach
    void setUp() throws Exception {
        MockitoAnnotations.openMocks(this);
        abacatePayV2 = new AbacatePayV2("apiKey");
        setClientMock(abacatePayV2, v2Client);
    }

    private void setClientMock(AbacatePayV2 target, AbacatePayV2Client mockClient) throws Exception {
        Field clientField = AbacatePayV2.class.getDeclaredField("client");
        clientField.setAccessible(true);
        clientField.set(target, mockClient);
    }

    @Test
    void shouldReturnCheckoutEnvelopeOnCreateSuccess() {
        CreateCheckoutRequest data = CreateCheckoutRequest.builder()
                .item(com.abacatepay.model.v2.checkout.CheckoutItem.builder()
                        .id("prod_x")
                        .quantity(1)
                        .build())
                .build();
        CheckoutEnvelope expected = new CheckoutEnvelope();
        when(v2Client.createCheckout(data)).thenReturn(expected);

        CheckoutEnvelope result = abacatePayV2.checkouts().create(data);
        verify(v2Client, times(1)).createCheckout(data);
        Assertions.assertSame(expected, result);
    }

    @Test
    void shouldReturnCheckoutEnvelopeWithErrorOnCreateFailure() {
        CreateCheckoutRequest data = CreateCheckoutRequest.builder()
                .item(com.abacatepay.model.v2.checkout.CheckoutItem.builder()
                        .id("prod_x")
                        .quantity(1)
                        .build())
                .build();
        when(v2Client.createCheckout(data)).thenThrow(new IllegalArgumentException("bad"));

        CheckoutEnvelope result = abacatePayV2.checkouts().create(data);
        Assertions.assertEquals("bad", result.getError());
        Assertions.assertEquals(Boolean.FALSE, result.getSuccess());
    }

    @Test
    void shouldListCheckoutsWithEmptyQueryWhenNull() {
        CheckoutListEnvelope expected = new CheckoutListEnvelope();
        when(v2Client.listCheckouts(CheckoutListQuery.empty())).thenReturn(expected);

        CheckoutListEnvelope result = abacatePayV2.checkouts().list(null);
        verify(v2Client).listCheckouts(CheckoutListQuery.empty());
        Assertions.assertSame(expected, result);
    }

    @Test
    void shouldGetCheckoutById() {
        CheckoutEnvelope expected = new CheckoutEnvelope();
        when(v2Client.getCheckout("bill_1")).thenReturn(expected);

        CheckoutEnvelope result = abacatePayV2.checkouts().get("bill_1");
        verify(v2Client).getCheckout("bill_1");
        Assertions.assertSame(expected, result);
    }

    @Test
    void shouldCreateCustomer() {
        CreateCustomerRequest req = CreateCustomerRequest.builder().email("a@b.com").build();
        CustomerEnvelope expected = new CustomerEnvelope();
        when(v2Client.createCustomer(req)).thenReturn(expected);

        Assertions.assertSame(expected, abacatePayV2.customers().create(req));
        verify(v2Client).createCustomer(req);
    }

    @Test
    void shouldListCustomersWithDefaultQuery() {
        CustomerListEnvelope expected = new CustomerListEnvelope();
        when(v2Client.listCustomers(CustomerListQuery.empty())).thenReturn(expected);

        Assertions.assertSame(expected, abacatePayV2.customers().list(null));
        verify(v2Client).listCustomers(CustomerListQuery.empty());
    }

    @Test
    void shouldGetStore() {
        StoreEnvelope expected = new StoreEnvelope();
        when(v2Client.getStore()).thenReturn(expected);

        Assertions.assertSame(expected, abacatePayV2.store().get());
        verify(v2Client).getStore();
    }

    @Test
    void shouldGetPublicMrr() {
        MrrEnvelope expected = new MrrEnvelope();
        when(v2Client.getPublicMrr()).thenReturn(expected);

        Assertions.assertSame(expected, abacatePayV2.publicMrr().mrr());
        verify(v2Client).getPublicMrr();
    }

    @Test
    void shouldListWebhooks() {
        WebhookListEnvelope expected = new WebhookListEnvelope();
        when(v2Client.listWebhooks(WebhookListQuery.empty())).thenReturn(expected);

        Assertions.assertSame(expected, abacatePayV2.webhooks().list(null));
        verify(v2Client).listWebhooks(WebhookListQuery.empty());
    }

    @Test
    void shouldCreateWebhook() {
        WebhookCreateRequest req = WebhookCreateRequest.builder()
                .name("w")
                .endpoint("https://example.com/hook")
                .secret("s")
                .event("checkout.completed")
                .build();
        com.abacatepay.model.v2.webhook.WebhookEnvelope expected =
                new com.abacatepay.model.v2.webhook.WebhookEnvelope();
        when(v2Client.createWebhook(req)).thenReturn(expected);

        Assertions.assertSame(expected, abacatePayV2.webhooks().create(req));
        verify(v2Client).createWebhook(req);
    }
}
