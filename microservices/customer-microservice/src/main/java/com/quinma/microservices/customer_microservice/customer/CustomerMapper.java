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
        Customer customer = new Customer();
        customer.setId(customerRequest.id());
        customer.setFirstName(customerRequest.firstName());
        customer.setLastName(customerRequest.lastName());
        customer.setEmail(customerRequest.email());
        customer.setPhone(customerRequest.phone());
        customer.setAddress(customerRequest.address());
        customer.setCity(customerRequest.city());
        return customer;
    }



}
