package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import uk.ac.cardiff.group6.logic.DiseaseAlertsService;
import uk.ac.cardiff.group6.models.datamodel.RegionsTableModel;
import uk.ac.cardiff.group6.models.form.alerts.CheckRegionWithCountryForm;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
public class DiseaseAlertsApiController {
    private final DiseaseAlertsService diseaseAlertsService;

    @Autowired
    public DiseaseAlertsApiController(DiseaseAlertsService diseaseAlertsService) {
        this.diseaseAlertsService = diseaseAlertsService;
    }

    @PostMapping("/region/searchWithCountry")
    public List<RegionsTableModel> checkWithCountry(@RequestBody CheckRegionWithCountryForm body) {
        return diseaseAlertsService.checkWithCountry(body);
    }
}
