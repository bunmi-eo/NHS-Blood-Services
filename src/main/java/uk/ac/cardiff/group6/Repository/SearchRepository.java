package uk.ac.cardiff.group6.Repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SearchRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<String> searchUsers(String name) {
        String sql = "SELECT name FROM users WHERE name LIKE ?";
        return jdbcTemplate.queryForList(sql, new Object[]{"%" + name + "%"}, String.class);
    }

    public List<String> findAllUsers() {
        String sql = "SELECT name FROM users";
        return jdbcTemplate.queryForList(sql, String.class);
    }
}