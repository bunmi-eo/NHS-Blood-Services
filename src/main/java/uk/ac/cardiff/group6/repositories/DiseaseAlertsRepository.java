package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import uk.ac.cardiff.group6.models.datamodel.DiseaseAlertsTableModel;
import uk.ac.cardiff.group6.models.datamodel.RegionsTableModel;
import uk.ac.cardiff.group6.models.form.alerts.CheckRegionWithCountryForm;

import java.util.List;

/**
 * Disease alerts data repository.
 */
public interface DiseaseAlertsRepository extends JpaRepository<DiseaseAlertsTableModel, Integer> {
    /**
     * Gets disease alerts for regions within a country.
     *
     * @param travelInfo The country and time period to check for alerts
     * @return A list of regions with disease alerts
     */
    @Query("SELECT r.region FROM DiseaseAlertsTableModel r WHERE r.region.country.countryId = :#{#travelInfo.countryId} AND r.startDate <= :#{#travelInfo.arrivalDate} AND ((r.endDate >= :#{#travelInfo.departureDate}) OR (r.endDate IS NULL)) ORDER BY r.region.regionName")
    List<RegionsTableModel> findDiseaseAlertWithCountry(@Param("travelInfo") CheckRegionWithCountryForm travelInfo);

    @Query("SELECT d FROM DiseaseAlertsTableModel d WHERE d.region.regionId = :regionId")
    List<DiseaseAlertsTableModel> findAlertsByRegionId(@Param("regionId") Integer regionId);

    @Query("SELECT d FROM DiseaseAlertsTableModel d WHERE d.country.countryId = :countryId")
    List<DiseaseAlertsTableModel> findAlertsByCountryId(@Param("countryId") Integer countryId);
}
