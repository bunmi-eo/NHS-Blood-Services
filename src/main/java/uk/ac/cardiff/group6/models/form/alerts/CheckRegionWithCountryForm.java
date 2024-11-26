package uk.ac.cardiff.group6.models.form.alerts;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Form model for checking regions with countries.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckRegionWithCountryForm {
    private Integer countryId;
    private java.sql.Date arrivalDate;
    private java.sql.Date departureDate;
}
