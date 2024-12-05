package uk.ac.cardiff.group6.repositories;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class HomeRepository {

    @Autowired
    private DiseaseEntryRepository diseaseEntryRepository;

    public long countDistinctCountriesWithDiseases() {
        return diseaseEntryRepository.countDistinctByCountry();
    }
}