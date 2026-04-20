package com.abacatepay.model;

import com.abacatepay.model.v2.publicmrr.MerchantInfoEnvelope;
import com.abacatepay.model.v2.publicmrr.MrrEnvelope;
import com.abacatepay.model.v2.publicmrr.PublicMrrRevenueQuery;
import com.abacatepay.model.v2.publicmrr.RevenueEnvelope;

public interface IAbacatePayPublicMrr {

    MerchantInfoEnvelope merchantInfo();

    MrrEnvelope mrr();

    RevenueEnvelope revenue(PublicMrrRevenueQuery query);
}
