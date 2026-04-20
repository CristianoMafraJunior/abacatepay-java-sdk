package com.abacatepay.model;

import com.abacatepay.model.v2.product.CreateProductRequest;
import com.abacatepay.model.v2.product.ProductEnvelope;
import com.abacatepay.model.v2.product.ProductGetQuery;
import com.abacatepay.model.v2.product.ProductListEnvelope;
import com.abacatepay.model.v2.product.ProductListQuery;

public interface IAbacatePayProducts {

    ProductEnvelope create(CreateProductRequest data);

    ProductListEnvelope list(ProductListQuery query);

    ProductEnvelope get(ProductGetQuery query);

    ProductEnvelope delete(String id);
}
