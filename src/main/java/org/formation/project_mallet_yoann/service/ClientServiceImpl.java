package org.formation.project_mallet_yoann.service;

import lombok.RequiredArgsConstructor;
import org.formation.project_mallet_yoann.dto.ClientCreateDto;
import org.formation.project_mallet_yoann.dto.ClientDto;
import org.formation.project_mallet_yoann.dto.ClientUpdateDto;
import org.formation.project_mallet_yoann.entity.Client;
import org.formation.project_mallet_yoann.entity.CurrentAccount;
import org.formation.project_mallet_yoann.exception.AccountNotEmptyException;
import org.formation.project_mallet_yoann.mapper.ClientMapper;
import org.formation.project_mallet_yoann.repository.ClientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ClientServiceImpl implements ClientService {

    private final ClientRepository repository;
    private final ClientMapper mapper;

    @Override
    public List<ClientDto> allClients() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public Optional<ClientDto> oneClient(Long id) {
        return repository.findById(id).map(mapper::toDto);
    }

    @Override
    @Transactional
    public ClientDto create(ClientCreateDto dto) {
        Client client = mapper.toEntity(dto);
        CurrentAccount account = new CurrentAccount();
        account.setAccountNumber(UUID.randomUUID().toString());
        account.setCreatedAt(new Date());
        client.setCurrentAccount(account);
        return mapper.toDto(repository.save(client));
    }

    @Override
    @Transactional
    public Optional<ClientDto> update(Long id, ClientUpdateDto dto) {
        return repository.findById(id).map(existing -> {
            mapper.updateEntity(existing, dto);
            return mapper.toDto(existing);
        });
    }

    @Override
    @Transactional
    public boolean delete(Long id) {
        Optional<Client> client = repository.findById(id);
        if (client.isEmpty()) {
            return false;
        }
        Client existing = client.get();
        if ((existing.getCurrentAccount() != null && existing.getCurrentAccount().getBalance() != 0)
                || (existing.getSavingAccount() != null && existing.getSavingAccount().getBalance() != 0)) {
            throw new AccountNotEmptyException();
        }
        repository.delete(existing);
        return true;
    }
}
