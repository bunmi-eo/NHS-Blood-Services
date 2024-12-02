package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import uk.ac.cardiff.group6.models.datamodel.DiseaseAlertsTableModel;
import uk.ac.cardiff.group6.models.form.AlertForm;
//import uk.ac.cardiff.group6.models.datamodel.TravelHistoryTableModel;
//import uk.ac.cardiff.group6.models.form.TravelQuestionnaireForm;

import java.util.List;

@Repository
public interface AlertRepository extends JpaRepository<DiseaseAlertsTableModel, Integer> {
    @Query("SELECT COUNT(t.diseaseAlertsId) FROM DiseaseAlertsTableModel t " +
            "WHERE (t.country.countryId = :#{#alert.countryId} AND t.region.regionId IS NULL)" +
            " OR (t.region.regionId = :#{#alert.regionId} AND t.country.countryId IS NULL) AND " +
            "t.startDate = :#{#alert.startDate} AND t.endDate = :#{#alert.endDate}")
    long checkIfExists(@Param("alert") AlertForm.Alert alert);

    @Query("SELECT t FROM DiseaseAlertsTableModel t WHERE t.disease.diseaseId = :diseaseId")
    List<DiseaseAlertsTableModel> searchDiseaseAlertsTableModelByDiseaseId(int diseaseId);
}
