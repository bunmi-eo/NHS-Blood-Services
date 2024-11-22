package uk.ac.cardiff.group6.models.datamodel;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "travel_histories")
public class TravelHistoryTableModel {
    private @Id @GeneratedValue(strategy = GenerationType.IDENTITY) int travelHistoryId;

    // Foreign key to the user table
    @ManyToOne
    @JoinColumn(name = "userId", referencedColumnName = "userId")
    private UsersTableModel user;

    // Foreign key to the region table
    @ManyToOne
    @JoinColumn(name = "regionId", referencedColumnName = "regionId")
    private RegionsTableModel region;

    private java.sql.Date startDate;
    private java.sql.Date endDate;
}