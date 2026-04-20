package com.abacatepay.model.v2.checkout;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;
import lombok.Singular;

import java.util.List;
import java.util.Map;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateCheckoutRequest {

    @Singular("item")
    private List<CheckoutItem> items;

    private List<PaymentMethod> methods;
    private String returnUrl;
    private String completionUrl;
    private String customerId;

    @Singular("coupon")
    private List<String> coupons;

    private String externalId;
    private Map<String, Object> metadata;

    /** Opcional; pagamento único é o padrão da API quando omitido. */
    private CheckoutFrequency frequency;
}
