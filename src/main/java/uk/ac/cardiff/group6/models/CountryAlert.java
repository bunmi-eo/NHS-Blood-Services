package uk.ac.cardiff.group6.models;

import lombok.Getter;

import java.sql.Timestamp;

@Getter
public class CountryAlert {

    // Getters and setters
    private Long countryAlertID;
    private Long countryID;
    private Long diseaseID;
    private Integer alertLevel;
    private Timestamp created;
    private String countryName;

    public void setCountryAlertID(Long countryAlertID) {
        this.countryAlertID = countryAlertID;
    }

    public void setCountryID(Long countryID) {
        this.countryID = countryID;
    }

    public void setDiseaseID(Long diseaseID) {
        this.diseaseID = diseaseID;
    }

    public void setAlertLevel(Integer alertLevel) {
        this.alertLevel = alertLevel;
    }

    public void setCreated(Timestamp created) {
        this.created = created;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }
}
