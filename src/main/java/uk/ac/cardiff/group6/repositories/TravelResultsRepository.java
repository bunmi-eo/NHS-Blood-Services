package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import uk.ac.cardiff.group6.models.datamodel.TravelResultsTableModel;
import org.springframework.stereotype.Repository;

@Repository
public interface TravelResultsRepository extends JpaRepository<TravelResultsTableModel, Integer> {
}

