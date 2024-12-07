package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import uk.ac.cardiff.group6.logic.DiseaseAlertsService;
import uk.ac.cardiff.group6.models.datamodel.RegionsTableModel;
import uk.ac.cardiff.group6.models.form.alerts.CheckRegionWithCountryForm;
import uk.ac.cardiff.group6.models.web.RegionAlertsWeb;

import java.util.List;

/**
 * API controller for disease alerts.
 */
@RestController
@RequestMapping("/api/alerts")
public class DiseaseAlertsApiController {
    private final DiseaseAlertsService diseaseAlertsService;

    /**
     * Constructor for the disease alerts API controller.
     * @param diseaseAlertsService The disease alerts service.
     */
    @Autowired
    public DiseaseAlertsApiController(DiseaseAlertsService diseaseAlertsService) {
        this.diseaseAlertsService = diseaseAlertsService;
    }

    /**
     * Method that facilitates the checking of disease alerts within a region using the country ID.
     * @param body Check region with country form.
     * @return The list of regions table model.
     */
    @PostMapping("/region/searchWithCountry")
    public List<RegionAlertsWeb> checkWithCountry(@RequestBody CheckRegionWithCountryForm body) {
        return diseaseAlertsService.checkWithCountry(body);
    }
}
