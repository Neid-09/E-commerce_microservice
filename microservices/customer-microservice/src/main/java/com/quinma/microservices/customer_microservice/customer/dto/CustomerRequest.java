package com.quinma.microservices.customer_microservice.customer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record CustomerRequest(
    String id,
    @NotNull(message = "First name cannot be null")
    String firstName,
    @NotNull(message = "Last name cannot be null")
    String lastName,
    @NotNull(message = "Email cannot be null")
    @Email(message = "Email should be valid")
    String email,
    @NotNull(message = "Phone cannot be null")
    String phone,
    String address,
    String city
) {

}
