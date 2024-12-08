package uk.ac.cardiff.group6.models.datamodel;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Regions data model.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "regions")
public class RegionsTableModel {
    private @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Integer regionId;

    // Foreign key to the country table
    @ManyToOne
    @JoinColumn(name = "countryId", referencedColumnName = "countryId")
    private CountryTableModel country;

    private @Lob String regionName;
}
