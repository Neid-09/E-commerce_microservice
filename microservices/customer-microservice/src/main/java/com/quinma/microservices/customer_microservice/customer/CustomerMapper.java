package com.quinma.microservices.customer_microservice.customer;

import org.springframework.stereotype.Component;

import com.quinma.microservices.customer_microservice.customer.dto.CustomerRequest;
import com.quinma.microservices.customer_microservice.customer.dto.CustomerResponse;

@Component
public class CustomerMapper {

    public CustomerResponse toCustomerResponse(Customer customer) {
        return CustomerResponse.builder()
                .id(customer.getId())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .email(customer.getEmail())
                .phone(customer.getPhone())
                .address(customer.getAddress())
                .city(customer.getCity())
                .build();
    }

    public Customer toCustomerEntity(CustomerRequest customerRequest) {
        return Customer.builder()
                .id(customerRequest.id())
                .firstName(customerRequest.firstName())
                .lastName(customerRequest.lastName())
                .email(customerRequest.email())
                .phone(customerRequest.phone())
                .address(customerRequest.address())
                .city(customerRequest.city())
                .build();
    }



}
