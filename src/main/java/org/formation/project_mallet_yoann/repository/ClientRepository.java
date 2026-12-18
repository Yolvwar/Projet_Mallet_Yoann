package org.formation.project_mallet_yoann.repository;

import org.formation.project_mallet_yoann.entity.Client;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
