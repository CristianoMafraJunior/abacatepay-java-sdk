package com.abacatepay.model;

import com.abacatepay.model.v2.pix.PixGetQuery;
import com.abacatepay.model.v2.pix.PixListQuery;
import com.abacatepay.model.v2.pix.PixSendRequest;
import com.abacatepay.model.v2.pix.PixTransactionEnvelope;
import com.abacatepay.model.v2.pix.PixTransactionListEnvelope;

public interface IAbacatePayPix {

    PixTransactionEnvelope send(PixSendRequest data);

    PixTransactionEnvelope get(PixGetQuery query);

    PixTransactionListEnvelope list(PixListQuery query);
}
