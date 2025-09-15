package com.quinma.microservices.customer_microservice.customer.service;


import java.util.List;

import com.quinma.microservices.customer_microservice.customer.dto.CustomerRequest;
import com.quinma.microservices.customer_microservice.customer.dto.CustomerResponse;

public interface ICustomerService {

    List<CustomerResponse> getAllCustomers();
    CustomerResponse getCustomerById(String id);
    CustomerResponse createCustomer(CustomerRequest customerRequest);
    CustomerResponse updateCustomer(String id, CustomerRequest customerRequest);
    boolean deleteCustomer(String id);

}
