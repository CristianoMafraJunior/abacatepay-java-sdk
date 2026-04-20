package com.abacatepay.model;

import com.abacatepay.model.v2.coupon.CouponEnvelope;
import com.abacatepay.model.v2.coupon.CouponGetQuery;
import com.abacatepay.model.v2.coupon.CouponListEnvelope;
import com.abacatepay.model.v2.coupon.CouponListQuery;
import com.abacatepay.model.v2.coupon.CreateCouponRequest;

public interface IAbacatePayCoupons {

    CouponEnvelope create(CreateCouponRequest data);

    CouponListEnvelope list(CouponListQuery query);

    CouponEnvelope get(CouponGetQuery query);

    CouponEnvelope delete(String id);

    CouponEnvelope toggle(String id);
}
