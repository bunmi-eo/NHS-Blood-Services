package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import uk.ac.cardiff.group6.models.datamodel.DiseasesTableModel;

public interface DiseasesRepository extends JpaRepository<DiseasesTableModel, Integer> {

}
