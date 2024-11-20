package uk.ac.cardiff.group6.models.datamodel;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CountryTableModel {
    private long countryID;
    private String countryName;
}
