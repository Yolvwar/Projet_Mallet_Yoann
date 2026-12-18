package org.formation.project_mallet_yoann.entity;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class CurrentAccount extends Account{
    private double overdraftLimit = 1000;
}
