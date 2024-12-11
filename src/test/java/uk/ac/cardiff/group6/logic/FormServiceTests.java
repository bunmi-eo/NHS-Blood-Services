package uk.ac.cardiff.group6.logic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import uk.ac.cardiff.group6.repositories.FormRepository;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD) // Load test data
@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD) // Clean up after tests
public class FormServiceTests {

    @Autowired
    private FormService formService;

    @Autowired
    private FormRepository formRepository;

    @Test
    void testGetLastTravelDateByUserId() {
        LocalDate expectedLastTravelDate = formRepository.findLastTravelDateByUserId(1); // Example user ID
        assertNotNull(expectedLastTravelDate);

        long daysSinceLastFilled = ChronoUnit.DAYS.between(expectedLastTravelDate, LocalDate.now());
        String expectedLastTravelDateString = daysSinceLastFilled + " days ago";

        String actualLastTravelDate = formService.getLastTravelDateByUserId();
        assertNotNull(actualLastTravelDate);
        assertEquals(expectedLastTravelDateString, actualLastTravelDate);
    }
}