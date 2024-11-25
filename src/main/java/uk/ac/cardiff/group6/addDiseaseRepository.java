package uk.ac.cardiff.group6;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;


@Repository
public class addDiseaseRepository {
    private JdbcTemplate jdbc;
    private RowMapper<Disease> DiseaseMapper;

    public addDiseaseRepository(JdbcTemplate aJdbc) {
        this.jdbc = aJdbc;

        setDiseaseMapper();

    }

    public void save(Disease aDisease) {

        if (aDisease.isNew()) {
            insert(aDisease);
        } else {
            update(aDisease);
        }
    }

    private void insert(Disease aDisease) {
        String menuInsertSql =
                "insert into diseases " +
                        "(name, description)" +
                        " values (?,?)";
        jdbc.update(menuInsertSql,
                aDisease.getName(),
                aDisease.getDescription()
                );

    }
}