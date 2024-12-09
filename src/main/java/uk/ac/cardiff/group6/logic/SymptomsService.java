package uk.ac.cardiff.group6.logic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import uk.ac.cardiff.group6.models.datamodel.DiseaseSymptomsTableModel;
import uk.ac.cardiff.group6.repositories.SymptomsRepository;


@Service
public class SymptomsService {

    private SymptomsRepository symptomsRepository;

    @Autowired
    public SymptomsService(SymptomsRepository symptomsRepository) {
        this.symptomsRepository = symptomsRepository;
    }

    public void save(DiseaseSymptomsTableModel body) {
        symptomsRepository.save(body);
    }

    // Check if a disease with the given name exists
    public boolean existsByName(String name) {
        return symptomsRepository.existsBySymptom(name);
    }
    // Check if a disease with the given SNOMED CT ID exists
    public boolean existsByCode(String code) {
        return symptomsRepository.existsByCode(code);
    }


}
