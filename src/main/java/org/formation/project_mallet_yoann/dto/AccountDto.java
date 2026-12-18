package org.formation.project_mallet_yoann.dto;

import java.util.Date;

public record AccountDto(
        Long id,
        String accountNumber,
        double balance,
        Date createdAt,
        String type,
        Double overdraftLimit,
        Double interestRate
) {}
