package uk.ac.cardiff.group6.logic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD) // Load test data
@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD) // Clean up after tests

public class DonorAlertServiceTests {

    @Autowired
    private DonorAlertService donorAlertService;

    @Test
    void testGetDonorAlerts() {
        // Get all donor alerts
        List<Map<String, Object>> donorAlerts = donorAlertService.getDonorAlerts(1);
        assertNotNull(donorAlerts);
        assertEquals(2, donorAlerts.size());
    }
}

