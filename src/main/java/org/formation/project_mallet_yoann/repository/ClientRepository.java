package org.formation.project_mallet_yoann.repository;

import org.formation.project_mallet_yoann.entity.Client;

import java.util.List;

public interface ClientRepository {
    List<Client> findAll();
    List<Client> findByAccountNumber(String accountNumber);
}
