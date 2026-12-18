package org.formation.project_mallet_yoann.dto;

public record ClientDto(
        Long id,
        String name,
        String firstname,
        String address,
        String postal_code,
        String town,
        String phone,
        Long currentAccountId,
        Long savingAccountId
) {}
