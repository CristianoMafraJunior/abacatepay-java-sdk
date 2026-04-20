package com.abacatepay.model.v2.subscription;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SubscriptionCancelRequest {
    private String id;
}
