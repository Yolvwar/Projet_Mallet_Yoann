package org.formation.project_mallet_yoann.service;

import org.formation.project_mallet_yoann.dto.ClientCreateDto;
import org.formation.project_mallet_yoann.dto.ClientDto;
import org.formation.project_mallet_yoann.dto.ClientUpdateDto;

import java.util.List;
import java.util.Optional;

public interface ClientService {
    List<ClientDto> allClients();
    Optional<ClientDto> oneClient(Long id);
    ClientDto create(ClientCreateDto dto);
    Optional<ClientDto> update(Long id, ClientUpdateDto dto);
    boolean delete(Long id);
}

