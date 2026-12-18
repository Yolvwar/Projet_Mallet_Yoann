package org.formation.project_mallet_yoann.service;

import lombok.RequiredArgsConstructor;
import org.formation.project_mallet_yoann.dto.AccountDto;
import org.formation.project_mallet_yoann.entity.SavingAccount;
import org.formation.project_mallet_yoann.mapper.AccountMapper;
import org.formation.project_mallet_yoann.repository.AccountRepository;
import org.formation.project_mallet_yoann.repository.ClientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AccountServiceImpl implements AccountService {

    private final AccountRepository repository;
    private final ClientRepository clientRepository;
    private final AccountMapper mapper;

    @Override
    @Transactional
    public Optional<AccountDto> createSavingAccount(Long clientId) {
        return clientRepository.findById(clientId).map(client -> {
            SavingAccount account = new SavingAccount();
            account.setAccountNumber(UUID.randomUUID().toString());
            account.setCreatedAt(new Date());
            client.setSavingAccount(repository.save(account));
            return mapper.toDto(account);
        });
    }

    @Override
    public Optional<AccountDto> oneAccount(Long id) {
        return repository.findById(id).map(mapper::toDto);
    }

    @Override
    public Optional<List<AccountDto>> clientAccounts(Long clientId) {
        return clientRepository.findById(clientId).map(client -> {
            List<AccountDto> accounts = new ArrayList<>();
            if (client.getCurrentAccount() != null) {
                accounts.add(mapper.toDto(client.getCurrentAccount()));
            }
            if (client.getSavingAccount() != null) {
                accounts.add(mapper.toDto(client.getSavingAccount()));
            }
            return accounts;
        });
    }

}
