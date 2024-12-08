package uk.ac.cardiff.group6.models.datamodel;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Disease alerts data model.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "disease_alerts")
public class DiseaseAlertsTableModel {
    private @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Integer diseaseAlertsId;

    // Foreign key to the country table
    @ManyToOne
    @JoinColumn(name = "countryId", referencedColumnName = "countryId")
    private CountryTableModel country;

    // Foreign key to the region table
    @ManyToOne
    @JoinColumn(name = "regionId", referencedColumnName = "regionId")
    private RegionsTableModel region;

    // Foreign key to the diseases table
    @ManyToOne
    @JoinColumn(name = "diseaseId", referencedColumnName = "diseaseId")
    private DiseasesTableModel disease;

    private Integer alertLevel;

    @Column(nullable = false)
    private java.sql.Date startDate;

    private java.sql.Date endDate;

    private java.sql.Date created;
}
