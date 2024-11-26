package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import uk.ac.cardiff.group6.models.datamodel.DiseaseAlertsTableModel;
import uk.ac.cardiff.group6.models.datamodel.RegionsTableModel;

import java.util.List;

public interface DiseaseAlertsRepository extends JpaRepository<DiseaseAlertsTableModel, Integer> {
    @Query("SELECT r.region FROM DiseaseAlertsTableModel r WHERE r.region.country.countryId = :countryId AND r.startDate <= :arrivalDate AND ((r.endDate >= :departureDate) OR (r.endDate IS NULL))")
    List<RegionsTableModel> findDiseaseAlertWithCountry(
            Integer countryId,
            java.sql.Date arrivalDate,
            java.sql.Date departureDate
    );
}
