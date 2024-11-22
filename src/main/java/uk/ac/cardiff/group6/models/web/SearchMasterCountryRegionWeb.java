package uk.ac.cardiff.group6.models.web;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SearchMasterCountryRegionWeb {
    private int regionID;
    private String countryName;
}
