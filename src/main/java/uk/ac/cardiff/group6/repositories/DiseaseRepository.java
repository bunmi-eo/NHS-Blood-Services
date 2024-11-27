package uk.ac.cardiff.group6.repositories;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import uk.ac.cardiff.group6.logic.Disease;


@Repository
public class DiseaseRepository {
    private JdbcTemplate jdbc;
    private RowMapper<Disease> DiseaseMapper;

    public DiseaseRepository(JdbcTemplate aJdbc) {
        this.jdbc = aJdbc;

    }

    public void save(Disease aDisease) {

        if (aDisease.isNew()) {
            insert(aDisease);
        }
    }

    private void insert(Disease aDisease) {
        String diseaseInsertSql =
                "insert into diseases " +
                        "(name, description)" +
                        " values (?,?)";
        jdbc.update(diseaseInsertSql,
                aDisease.getName(),
                aDisease.getDescription()
                );

    }
}