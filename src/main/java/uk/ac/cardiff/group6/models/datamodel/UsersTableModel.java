package uk.ac.cardiff.group6.models.datamodel;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class UsersTableModel {
    private long userID;
    private String email;
    private String password;
    private String salt;
    private long nhsNumber;
    private boolean isStaff;
    private LocalDate created;
}