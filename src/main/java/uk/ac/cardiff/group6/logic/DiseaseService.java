package uk.ac.cardiff.group6.logic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import uk.ac.cardiff.group6.models.form.DiseaseForm;
import uk.ac.cardiff.group6.repositories.DiseaseRepository;
import uk.ac.cardiff.group6.models.datamodel.DiseasesTableModel;


@Service
public class DiseaseService {

    private DiseaseRepository diseaseRepository;

    @Autowired
    public DiseaseService(DiseaseRepository diseaseRepository) {
        this.diseaseRepository = diseaseRepository;
    }

    public void save(DiseasesTableModel body) {
        diseaseRepository.save(body);
    }

    // Check if a disease with the given name exists
    public boolean existsByName(String name) {
        return diseaseRepository.existsByName(name);
    }
    // Check if a disease with the given SNOMED CT ID exists
    public boolean existsByCode(String code) {
        return diseaseRepository.existsByCode(code);
    }


}
