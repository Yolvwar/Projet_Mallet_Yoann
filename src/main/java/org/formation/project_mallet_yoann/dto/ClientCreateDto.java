package org.formation.project_mallet_yoann.dto;

import jakarta.validation.constraints.NotBlank;

public record ClientCreateDto(
        @NotBlank(message = "Name is mandatory")
        String name,
        @NotBlank(message = "Firstname is mandatory")
        String firstname,
        @NotBlank(message = "An address is mandatory")
        String address,
        @NotBlank(message = "A postal code is mandatory")
        String postal_code,
        @NotBlank(message = "A town is mandatory")
        String town,
        @NotBlank(message = "A phone number is mandatory")
        String phone
) {}
