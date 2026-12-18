package org.formation.project_mallet_yoann.repository;

import org.formation.project_mallet_yoann.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
}
