package uk.ac.cardiff.group6.repositories;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import uk.ac.cardiff.group6.models.CountryAlert;

import java.util.List;

@Repository
public class CountryAlertRepository {

    private final JdbcTemplate jdbcTemplate;

    public CountryAlertRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // finds alerts related to list of CountryIDs given
    public List<CountryAlert> getAlertsByCountryIDs(List<Long> countryIDs) {
        // returns empty list if CountryIDs is empty
        if (countryIDs.isEmpty()) {
            return List.of();
        }

        // SQL query to get country alerts for the countries in the provided countryIDs list
        String sql = "SELECT ca.country_alert_ID, ca.country_ID, ca.disease_ID, ca.alert_level, c.country_name " +
                "FROM country_alerts ca " +
                "JOIN country c ON ca.country_ID = c.country_ID " +
                "WHERE ca.country_ID IN (" + String.join(",", countryIDs.stream().map(String::valueOf).toArray(String[]::new)) + ")";

        // Execute the query and map the result to CountryAlert objects
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            CountryAlert countryAlert = new CountryAlert();
            countryAlert.setCountryAlertID(rs.getLong("country_alert_ID"));
            countryAlert.setCountryID(rs.getLong("country_ID"));
            countryAlert.setDiseaseID(rs.getLong("disease_ID"));
            countryAlert.setAlertLevel(rs.getInt("alert_level"));
            countryAlert.setCountryName(rs.getString("country_name"));
            return countryAlert;
        });
    }
}
