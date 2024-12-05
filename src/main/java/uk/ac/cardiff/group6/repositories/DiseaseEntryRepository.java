package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uk.ac.cardiff.group6.entities.DiseaseEntry;

@Repository
public interface DiseaseEntryRepository extends JpaRepository<DiseaseEntry, Long> {
    long countDistinctByCountry();
}