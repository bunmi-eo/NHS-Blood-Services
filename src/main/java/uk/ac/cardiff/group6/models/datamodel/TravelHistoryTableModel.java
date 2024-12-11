package uk.ac.cardiff.group6.models.datamodel;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Travel history data model.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "travel_histories")
public class TravelHistoryTableModel {
    private @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Integer travelHistoryId;

    // Foreign key to the user table
    @ManyToOne
    @JoinColumn(name = "userId", referencedColumnName = "userId", nullable = false)
    private UsersTableModel user;

    // Foreign key to the country table
    @ManyToOne
    @JoinColumn(name = "countryId", referencedColumnName = "countryId", nullable = true)
    private CountryTableModel country;

    // Foreign key to the region table
    @ManyToOne
    @JoinColumn(name = "regionId", referencedColumnName = "regionId", nullable = true)
    private RegionsTableModel region;

    private java.sql.Date startDate;
    private java.sql.Date endDate;
}
