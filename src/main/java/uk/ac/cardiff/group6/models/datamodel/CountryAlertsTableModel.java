package uk.ac.cardiff.group6.models.datamodel;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "country_alerts")
public class CountryAlertsTableModel {
    private @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Integer countryAlertId;

    // Foreign key to the country table
    @ManyToOne
    @JoinColumn(name = "countryId", referencedColumnName = "countryId")
    private CountryTableModel country;

    // Foreign key to the diseases table
    @ManyToOne
    @JoinColumn(name = "diseaseId", referencedColumnName = "diseaseId")
    private DiseasesTableModel disease;

    private Integer alertLevel;

    private java.sql.Date created;
}