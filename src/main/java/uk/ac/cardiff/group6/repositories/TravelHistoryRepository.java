package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import uk.ac.cardiff.group6.models.datamodel.TravelHistoryTableModel;
import uk.ac.cardiff.group6.models.form.TravelQuestionnaireForm;

@Repository
public interface TravelHistoryRepository extends JpaRepository<TravelHistoryTableModel, Integer> {
    @Query("SELECT COUNT(*) FROM TravelHistoryTableModel t WHERE t.country.countryId = :#{#travelArea.countryId}  AND t.region.regionId = :#{#travelArea.regionId} AND t.startDate = :#{#travelArea.startDate} AND t.endDate = :#{#travelArea.endDate}")
    int checkIfExists(TravelQuestionnaireForm.TravelArea travelArea);
}
