package org.formation.project_mallet_yoann.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String firstname;
    private String address;
    private String postal_code;
    private String town;
    private String phone;


    public Client(String name, String firstname, String address, String postal_code, String town, String phone) {
        this.name = name;
        this.firstname = firstname;
        this.address = address;
        this.postal_code = postal_code;
        this.town = town;
        this.phone = phone;
    }
}
