package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uk.ac.cardiff.group6.models.datamodel.DiseasesTableModel;


@Repository
public interface DiseaseRepository extends JpaRepository<DiseasesTableModel, Integer> {

    boolean existsByName(String name); // Check if a disease with the given name exists

    boolean existsByCode(String code); // Check if a disease with the given SNOMED CT ID exists

}