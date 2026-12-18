package org.formation.project_mallet_yoann.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Data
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

    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    @JoinColumn(name = "curr_account_id", unique = true)
    private CurrentAccount currentAccount;

    @OneToOne(cascade = CascadeType.REMOVE)
    @JoinColumn(name = "saving_account_id", unique = true)
    private SavingAccount savingAccount;

    public Client(String name, String firstname, String address, String postal_code, String town, String phone) {
        this.name = name;
        this.firstname = firstname;
        this.address = address;
        this.postal_code = postal_code;
        this.town = town;
        this.phone = phone;
    }
}
