package org.formation.project_mallet_yoann.entity;

import jakarta.persistence.Entity;

@Entity
public class CurrentAccount extends Account{
    private double overdraftLimit = 1000;
}
