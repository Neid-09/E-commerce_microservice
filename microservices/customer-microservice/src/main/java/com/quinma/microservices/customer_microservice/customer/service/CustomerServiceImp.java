package com.quinma.microservices.customer_microservice.customer.service;

import org.springframework.stereotype.Service;

import com.quinma.microservices.customer_microservice.customer.CustomerMapper;
import com.quinma.microservices.customer_microservice.customer.CustomerRepository;
import com.quinma.microservices.customer_microservice.customer.dto.CustomerRequest;
import com.quinma.microservices.customer_microservice.customer.dto.CustomerResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerServiceImp implements ICustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Override
    public CustomerResponse getCustomerById(String id) {
        var customerEntity = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
        log.info("Customer retrieved with id: {}", id);
        return customerMapper.toCustomerResponse(customerEntity);
    }

    @Override
    public CustomerResponse createCustomer(CustomerRequest customerRequest) {
        var customerEntity = customerMapper.toCustomerEntity(customerRequest);
        var savedCustomer = customerRepository.save(customerEntity);
        log.info("Customer created with id: {}", savedCustomer.getId());
        return customerMapper.toCustomerResponse(savedCustomer);
    }

}
