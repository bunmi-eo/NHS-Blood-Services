package uk.ac.cardiff.group6.models.datamodel;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CountryTableModel {
    @Id
    private long countryID;
    private String countryName;
}
