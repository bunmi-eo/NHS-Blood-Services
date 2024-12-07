package uk.ac.cardiff.group6.models.web;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
/**
 * Web model for the region alerts list.
 */
public class RegionAlertsWeb {
    private Integer regionId;
    private String regionName;
}
