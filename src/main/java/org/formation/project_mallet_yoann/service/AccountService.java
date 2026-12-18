package org.formation.project_mallet_yoann.service;

import org.formation.project_mallet_yoann.dto.AccountDto;

import java.util.List;
import java.util.Optional;

public interface AccountService {
    Optional<AccountDto> createSavingAccount(Long clientId);
    Optional<AccountDto> oneAccount(Long id);
    Optional<List<AccountDto>> clientAccounts(Long clientId);
}
