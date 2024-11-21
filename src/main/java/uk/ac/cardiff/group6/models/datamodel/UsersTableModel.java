package uk.ac.cardiff.group6.models.datamodel;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsersTableModel {
    @Id
    private long userID;
    private String email;
    private String password;
    private String salt;
    private long nhsNumber;
    private boolean isStaff;
    private LocalDate created;
}