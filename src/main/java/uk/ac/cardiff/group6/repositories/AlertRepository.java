package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import uk.ac.cardiff.group6.logic.Alert;
import uk.ac.cardiff.group6.models.datamodel.DiseaseAlertsTableModel;

@Repository
public interface AlertRepository {

    boolean existsByName(String name); // Checks if alert with the given name exists


    void saveAlert(Alert alert);

}
