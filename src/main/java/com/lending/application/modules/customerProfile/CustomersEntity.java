package com.lending.application.modules.customerProfile;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "CUSTOMERS")
@Data
public class CustomersEntity {

    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "FIRST_NAME")
    private String firstName;

    @Column(name = "LAST_NAME")
    private String lastName;

    @Column(name = "USERNAME", unique = true)
    private String userName;

    @Column(name = "EMAIL", unique = true)
    private String email;

    @JsonIgnore
    @Column(name = "PASSWORD")
    private String password;

    @Column(name = "IDENTITY_NUMBER")
    private String identityNumber;

    @Column(name = "PHONE_NUMBER")
    private String phoneNumber;

    @Column(name="LOAN_LIMIT")
    private Double loanLimit;

    @Column(name = "PREFERRED_CHANNEL")
    private String preferredChannel;

}
