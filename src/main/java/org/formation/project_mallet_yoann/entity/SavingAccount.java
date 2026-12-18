package org.formation.project_mallet_yoann.entity;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class SavingAccount extends Account {
    private double interestRate = 0.03;
}
