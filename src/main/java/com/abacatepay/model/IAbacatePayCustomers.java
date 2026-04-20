package com.abacatepay.model;

import com.abacatepay.model.v2.customer.CreateCustomerRequest;
import com.abacatepay.model.v2.customer.CustomerEnvelope;
import com.abacatepay.model.v2.customer.CustomerGetQuery;
import com.abacatepay.model.v2.customer.CustomerListEnvelope;
import com.abacatepay.model.v2.customer.CustomerListQuery;

public interface IAbacatePayCustomers {

    CustomerEnvelope create(CreateCustomerRequest data);

    CustomerListEnvelope list(CustomerListQuery query);

    CustomerEnvelope get(CustomerGetQuery query);

    CustomerEnvelope delete(String id);
}
