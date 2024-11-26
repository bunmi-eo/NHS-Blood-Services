package uk.ac.cardiff.group6.logic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import uk.ac.cardiff.group6.models.datamodel.RegionsTableModel;
import uk.ac.cardiff.group6.models.form.alerts.CheckRegionWithCountryForm;
import uk.ac.cardiff.group6.repositories.DiseaseAlertsRepository;

import java.util.List;

@Service
public class DiseaseAlertsService {
    private final DiseaseAlertsRepository diseaseAlertsRepository;

    @Autowired
    public DiseaseAlertsService(DiseaseAlertsRepository diseaseAlertsRepository) {
        this.diseaseAlertsRepository = diseaseAlertsRepository;
    }

    public List<RegionsTableModel> checkWithCountry(CheckRegionWithCountryForm body) {
        return diseaseAlertsRepository.findDiseaseAlertWithCountry(body);
    }
}
