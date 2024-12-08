package uk.ac.cardiff.group6.models.datamodel;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * User data model.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class UsersTableModel {
    private @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Integer userId;
    private @Lob @Column(nullable=false) String email;
    private @Lob @Column(nullable=false) String password;
    private @Lob @Column(nullable=false) String salt;
    private long nhsNumber;
    private boolean isStaff;
    private java.sql.Date created;
}
