package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import uk.ac.cardiff.group6.models.datamodel.DiseasesTableModel;


@Repository
public interface DiseaseRepository extends JpaRepository<DiseasesTableModel, Integer> {

}