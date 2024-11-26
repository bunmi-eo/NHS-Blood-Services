package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import uk.ac.cardiff.group6.models.datamodel.DiseaseAlertsTableModel;

import java.util.List;

public interface DiseaseAlertsRepository extends JpaRepository<DiseaseAlertsTableModel, Long> {

    @Query("SELECT d FROM DiseaseAlertsTableModel d WHERE d.region.regionId = :regionId")
    List<DiseaseAlertsTableModel> findAlertsByRegionId(@Param("regionId") Integer regionId);

    @Query("SELECT d FROM DiseaseAlertsTableModel d WHERE d.country.countryId = :countryId")
    List<DiseaseAlertsTableModel> findAlertsByCountryId(@Param("countryId") Integer countryId);
}
