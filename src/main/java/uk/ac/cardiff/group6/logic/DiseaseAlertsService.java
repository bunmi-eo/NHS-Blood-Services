package uk.ac.cardiff.group6.logic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import uk.ac.cardiff.group6.models.datamodel.RegionsTableModel;
import uk.ac.cardiff.group6.models.form.alerts.CheckRegionWithCountryForm;
import uk.ac.cardiff.group6.models.web.RegionAlertsWeb;
import uk.ac.cardiff.group6.repositories.DiseaseAlertsRepository;

import java.util.List;

/**
 * Service for the disease alerts.
 */
@Service
public class DiseaseAlertsService {
    private final DiseaseAlertsRepository diseaseAlertsRepository;

    /**
     * Constructor for the disease alerts service.
     * @param diseaseAlertsRepository The disease alerts repository.
     */
    @Autowired
    public DiseaseAlertsService(DiseaseAlertsRepository diseaseAlertsRepository) {
        this.diseaseAlertsRepository = diseaseAlertsRepository;
    }

    /**
     * Check for disease alerts within a region using the country ID.
     * @param body Check region with country form.
     * @return The list of regions table model.
     */
    public List<RegionAlertsWeb> checkWithCountry(CheckRegionWithCountryForm body) {
        // Get the regions with disease alerts
        var regions = diseaseAlertsRepository.findDiseaseAlertWithCountry(body);

        // Map the regions to the web model
        return regions.stream().map(
                region -> new RegionAlertsWeb(region.getRegionId(), region.getRegionName())
        ).toList();
    }
}
