package uk.ac.cardiff.group6.repositories;


import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RegionRepository {

    private final JdbcTemplate jdbcTemplate;

    public RegionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Fetch country IDs based on the region IDs
    public List<Long> findCountryIdsByRegionIds(List<Long> regionIDs) {
        if (regionIDs.isEmpty()) {
            return List.of(); // Return an empty list if region IDs are empty
        }

        String sql = "SELECT country_ID FROM regions WHERE region_ID IN (?)";
        String inClause = String.join(",", regionIDs.stream().map(String::valueOf).toArray(String[]::new));
        return jdbcTemplate.queryForList(sql.replace("?", inClause), Long.class);
    }
}
