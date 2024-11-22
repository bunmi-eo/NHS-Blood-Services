package uk.ac.cardiff.group6.models;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String email;
    private String password;
    private String salt;
    private String name;
    private Long nhsNumber;
    private Boolean isStaff;

    @Column(insertable = false, updatable = false)
    private Timestamp created;
}

