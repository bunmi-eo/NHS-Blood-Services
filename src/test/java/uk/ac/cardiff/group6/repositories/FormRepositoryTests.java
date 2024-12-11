package uk.ac.cardiff.group6.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD) // Load test data
@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD) // Clean up after tests
public class FormRepositoryTests {

    @Autowired
    private FormRepository formRepository;

    @Test
    void testFindLastTravelDateByUserId() {
        LocalDate lastTravelDate = formRepository.findLastTravelDateByUserId(1); // Example user ID
        assertNotNull(lastTravelDate);

        // Calculate the expected value based on the current date and the test data
        LocalDate expectedDate = LocalDate.now().minusDays(19); // Adjust this based on your test data
        assertEquals(expectedDate, lastTravelDate);
    }
}