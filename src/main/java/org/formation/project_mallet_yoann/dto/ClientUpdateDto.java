package org.formation.project_mallet_yoann.dto;

public record ClientUpdateDto(
        String name,
        String firstname,
        String address,
        String postal_code,
        String town,
        String phone
) {}
