package uk.ac.cardiff.group6.models.datamodel;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegionsTableModel {
    private long regionID;
    private long countryID;
    private String regionName;
}