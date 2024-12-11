package uk.ac.cardiff.group6.models.datamodel;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Country data model.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "country")
public class CountryTableModel {
    private @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Integer countryId;
    private @Lob String countryName;
}
