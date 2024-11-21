package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import uk.ac.cardiff.group6.models.datamodel.TravelHistoryTableModel;

public interface TravelHistoryRepository extends JpaRepository<TravelHistoryTableModel, Long> {

}
