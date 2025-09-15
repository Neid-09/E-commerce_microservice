package com.quinma.microservices.customer_microservice.customer.dto;

import lombok.Builder;

@Builder
public record CustomerResponse(
    String id,
    String firstName,
    String lastName,
    String email,
    String phone,
    String address,
    String city
) {

}
