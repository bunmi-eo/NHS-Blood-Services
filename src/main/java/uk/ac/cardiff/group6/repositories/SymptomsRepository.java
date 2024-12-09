package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uk.ac.cardiff.group6.models.datamodel.DiseaseSymptomsTableModel;


@Repository
public interface SymptomsRepository extends JpaRepository<DiseaseSymptomsTableModel, Integer> {

    boolean existsBySymptom(String symptom);
    boolean existsByCode(String code);
}