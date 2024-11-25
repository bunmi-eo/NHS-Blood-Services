package uk.ac.cardiff.group6.models.datamodel;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "region_alerts")
public class RegionAlertsTableModel {
    private @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) Integer regionAlertId;

    // Foreign key to the region table
    @ManyToOne
    @JoinColumn(name = "regionId", referencedColumnName = "regionId")
    private RegionsTableModel region;

    // Foreign key to the diseases table
    @ManyToOne
    @JoinColumn(name = "diseaseId", referencedColumnName = "diseaseId")
    private DiseasesTableModel disease;

    private Integer alertLevel;

    private java.sql.Date created;
}