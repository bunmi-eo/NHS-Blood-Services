package uk.ac.cardiff.group6.models.web;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Web model for the region alerts list.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegionAlertsWeb {
    private Integer regionId;
    private String regionName;
}
