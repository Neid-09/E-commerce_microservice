package com.quinma.microservices.customer_microservice.customer.service;


import com.quinma.microservices.customer_microservice.customer.dto.CustomerRequest;
import com.quinma.microservices.customer_microservice.customer.dto.CustomerResponse;

public interface ICustomerService {

    //List<CustomerResponse> getAllCustomers();
    CustomerResponse getCustomerById(String id);
    CustomerResponse createCustomer(CustomerRequest customerRequest);
    //CustomerResponse updateCustomer(Long id, CustomerRequest customerRequest);
    //void deleteCustomer(Long id);

}
