package com.abacatepay.model;

import com.abacatepay.model.v2.payout.CreatePayoutRequest;
import com.abacatepay.model.v2.payout.PayoutEnvelope;
import com.abacatepay.model.v2.payout.PayoutListEnvelope;
import com.abacatepay.model.v2.payout.PayoutListQuery;

public interface IAbacatePayPayouts {

    PayoutEnvelope create(CreatePayoutRequest data);

    PayoutEnvelope get(String externalId);

    PayoutListEnvelope list(PayoutListQuery query);
}
