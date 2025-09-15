package com.quinma.microservices.customer_microservice.customer.service;

import java.util.List;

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
        log.info("Fetching customer with id: {}", id);
        var customerEntity = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
        log.info("Customer retrieved with id: {}", id);
        return customerMapper.toCustomerResponse(customerEntity);
    }

    @Override
    public CustomerResponse createCustomer(CustomerRequest customerRequest) {
        log.info("Creating customer with request: {}", customerRequest);
        var customerEntity = customerMapper.toCustomerEntity(customerRequest);
        var savedCustomer = customerRepository.save(customerEntity);
        log.info("Customer created with id: {}", savedCustomer.getId());
        return customerMapper.toCustomerResponse(savedCustomer);
    }

    @Override
    public List<CustomerResponse> getAllCustomers() {
        log.info("Fetching all customers");
        var customers = customerRepository.findAll();
        log.info("Retrieved {} customers", customers.size());
        return customers.stream()
                .map(customerMapper::toCustomerResponse)
                .toList();
    }

    @Override
    public CustomerResponse updateCustomer(String id, CustomerRequest customerRequest) {
        log.info("Updating customer with id: {}", id);
        var customerEntity = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
        
        log.info("Current customer data: {}", customerEntity);
        
        if (customerRequest.firstName() != null) {
            customerEntity.setFirstName(customerRequest.firstName());
        }
        if (customerRequest.lastName() != null) {
            customerEntity.setLastName(customerRequest.lastName());
        }
        if (customerRequest.email() != null) {
            customerEntity.setEmail(customerRequest.email());
        }
        if (customerRequest.phone() != null) {
            customerEntity.setPhone(customerRequest.phone());
        }
        if (customerRequest.address() != null) {
            customerEntity.setAddress(customerRequest.address());
        }
        if (customerRequest.city() != null) {
            customerEntity.setCity(customerRequest.city());
        }

        var updatedCustomer = customerRepository.save(customerEntity);
        log.info("Customer updated with id: {}", updatedCustomer.getId());
        return customerMapper.toCustomerResponse(updatedCustomer);
    }

    @Override
    public boolean deleteCustomer(String id) {
        log.info("Deleting customer with id: {}", id);
        if (!customerRepository.existsById(id)) {
            log.warn("Customer not found with id: {}", id);
            return false;
        }
        customerRepository.deleteById(id);
        log.info("Customer deleted with id: {}", id);
        return true;
    }

}
