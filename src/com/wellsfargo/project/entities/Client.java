package com.wellsfargo.project.entities;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private String firstName;
    private String lastName;

    @ManyToOne
    @JoinColumn(name = "advisor_id")
    private Advisor advisor;

    @OneToOne(mappedBy = "client", cascade = CascadeType.ALL)
    private Portfolio portfolio;

    public Client() {} // Required empty constructor

    public Client(String firstName, String lastName, Advisor advisor, Portfolio portfolio) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.advisor = advisor;
        this.portfolio = portfolio;
    }

    // Getters and Setters for all fields (omit id setter)
}