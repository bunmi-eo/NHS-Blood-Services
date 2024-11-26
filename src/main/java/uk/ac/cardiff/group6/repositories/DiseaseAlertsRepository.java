package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import uk.ac.cardiff.group6.models.datamodel.DiseaseAlertsTableModel;

import java.util.List;

public interface DiseaseAlertsRepository extends JpaRepository<DiseaseAlertsTableModel, Long> {
    List<DiseaseAlertsTableModel> findByRegionIdOrCountryId(Integer regionId, Integer countryId);
}

