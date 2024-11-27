package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import uk.ac.cardiff.group6.models.datamodel.TravelHistoryTableModel;
import uk.ac.cardiff.group6.models.form.TravelQuestionnaireForm;

import java.util.List;

@Repository
public interface TravelHistoryRepository extends JpaRepository<TravelHistoryTableModel, Integer> {
    @Query("SELECT t FROM TravelHistoryTableModel t WHERE t.user.userId = :userId")
    List<TravelHistoryTableModel> findByUserId(@Param("userId") int userId);
    @Query("SELECT COUNT(t.travelHistoryId) FROM TravelHistoryTableModel t WHERE (t.country.countryId = :#{#travelArea.countryId} AND t.region.regionId IS NULL) OR (t.region.regionId = :#{#travelArea.regionId} AND t.country.countryId IS NULL) AND t.startDate = :#{#travelArea.startDate} AND t.endDate = :#{#travelArea.endDate}")
    long checkIfExists(@Param("travelArea") TravelQuestionnaireForm.TravelArea travelArea);

    @Query("SELECT t FROM TravelHistoryTableModel t WHERE t.country.countryId = :countryId")
    List<TravelHistoryTableModel> searchTravelHistoryByCountryId(int countryId);
}
