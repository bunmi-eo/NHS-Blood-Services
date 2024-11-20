package uk.ac.cardiff.group6.repositories;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TravelHistoryRepository {

    private final JdbcTemplate jdbcTemplate;

    public TravelHistoryRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Long> getCountryIDsByUser(Long userID) {
        // Query to get all the country_IDs from the travel_histories table for the given user_ID
        String sql = "SELECT DISTINCT r.country_ID " +
                "FROM travel_histories th " +
                "JOIN regions r ON th.region_ID = r.region_ID " +
                "WHERE th.user_ID = ?";

        // Execute the query and return the result as a List of country IDs
        return jdbcTemplate.queryForList(sql, Long.class, userID);
    }
}
