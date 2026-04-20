package com.abacatepay.model;

import com.abacatepay.model.v2.transparent.CreateTransparentRequest;
import com.abacatepay.model.v2.transparent.PixQRCodeEnvelope;
import com.abacatepay.model.v2.transparent.PixQRCodeListEnvelope;
import com.abacatepay.model.v2.transparent.SimulateTransparentPaymentRequest;
import com.abacatepay.model.v2.transparent.TransparentChargeEnvelope;
import com.abacatepay.model.v2.transparent.TransparentCheckEnvelope;
import com.abacatepay.model.v2.transparent.TransparentListQuery;

public interface IAbacatePayTransparents {

    TransparentChargeEnvelope create(CreateTransparentRequest data);

    TransparentCheckEnvelope check(String id);

    PixQRCodeEnvelope simulatePayment(String id, SimulateTransparentPaymentRequest body);

    PixQRCodeListEnvelope list(TransparentListQuery query);
}
