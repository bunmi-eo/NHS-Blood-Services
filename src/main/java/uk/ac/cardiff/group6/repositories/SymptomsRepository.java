package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;
import uk.ac.cardiff.group6.models.datamodel.DiseaseSymptomsTableModel;


@Repository
@EnableJpaRepositories
public interface SymptomsRepository extends JpaRepository<DiseaseSymptomsTableModel, Integer> {

    boolean existsBySymptom(String symptom);
}