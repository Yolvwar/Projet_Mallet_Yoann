package org.formation.project_mallet_yoann.entity;

import jakarta.persistence.Entity;

@Entity
public class SavingAccount extends Account {
    private double interestRate = 0.03;
}
