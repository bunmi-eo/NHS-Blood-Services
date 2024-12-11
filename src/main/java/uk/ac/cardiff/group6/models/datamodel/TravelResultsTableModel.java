package uk.ac.cardiff.group6.models.datamodel;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Travel Results data model.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "travel_results")
public class TravelResultsTableModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer travelresultsid;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private UsersTableModel user;

    @Column(nullable = false)
    private Integer decision;

    @Lob
    @Column(nullable = true)
    private String notes;
}

