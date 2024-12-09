package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import uk.ac.cardiff.group6.models.datamodel.TravelHistoryTableModel;
import uk.ac.cardiff.group6.models.form.TravelQuestionnaireForm;

import java.util.List;

/**
 * Travel history data repository.
 */
@Repository
public interface TravelHistoryRepository extends JpaRepository<TravelHistoryTableModel, Integer> {
    
    /**
     * Searches for travel history entries by user ID.
     *
     * @param userId The ID of the user to search for
     * @return A list of travel history entries with the given user ID
     */
    @Query("SELECT t FROM TravelHistoryTableModel t WHERE t.user.userId = :userId")
    List<TravelHistoryTableModel> findByUserId(@Param("userId") int userId);

    /**
     * Checks if a travel history entry already exists.
     *
     * @param travelArea The travel area to check for
     * @return The number of entries that match the given travel area
     */
    @Query("SELECT COUNT(t.travelHistoryId) FROM TravelHistoryTableModel t WHERE (t.country.countryId = :#{#travelArea.countryId} AND t.region.regionId IS NULL) OR (t.region.regionId = :#{#travelArea.regionId} AND t.country.countryId IS NULL) AND t.startDate = :#{#travelArea.startDate} AND t.endDate = :#{#travelArea.endDate}")
    long checkIfExists(@Param("travelArea") TravelQuestionnaireForm.TravelArea travelArea);

    /**
     * Searches for travel history entries by country ID.
     *
     * @param countryId The ID of the country to search for
     * @return A list of travel history entries with the given country ID
     */
    @Query("SELECT t FROM TravelHistoryTableModel t WHERE t.country.countryId = :countryId")
    List<TravelHistoryTableModel> searchTravelHistoryByCountryId(int countryId);
}
