package uk.ac.cardiff.group6.logic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

import uk.ac.cardiff.group6.models.form.alerts.CheckRegionWithCountryForm;

@SpringBootTest
@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD) // Load test data
@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD) // Clean up after tests
public class DiseaseAlertsServiceTests {
    @Autowired
    private DiseaseAlertsService diseaseAlertsService;

    @Test
    void testCheckWithCountry() {
        // Check if the disease alert exists
        assertEquals(1, diseaseAlertsService.checkWithCountry(
                new CheckRegionWithCountryForm(2, java.sql.Date.valueOf("2024-11-14"), java.sql.Date.valueOf("2024-11-22"))
        ).size());
    }
}
