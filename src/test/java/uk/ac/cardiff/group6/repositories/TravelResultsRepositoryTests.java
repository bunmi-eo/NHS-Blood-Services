package uk.ac.cardiff.group6.repositories;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import java.util.Optional;
import uk.ac.cardiff.group6.models.datamodel.TravelResultsTableModel;

@SpringBootTest
@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD) // Load test data
@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD) // Clean up after tests
public class TravelResultsRepositoryTests {

    @Autowired
    private TravelResultsRepository travelResultsRepository;

    @Test
    void testFindByUserId_Exists() {

        Optional<TravelResultsTableModel> travelResult = travelResultsRepository.findByUserId(1);

        // Verify the result is present for userId 1
        assertTrue(travelResult.isPresent(), "Expected travel result for userId 1 to be found.");
    }

    @Test
    void testFindByUserId_NotFound() {

        Optional<TravelResultsTableModel> travelResult = travelResultsRepository.findByUserId(999);

        // Verify that no result is found for userId 999
        assertFalse(travelResult.isPresent(), "Expected no travel result for userId 999.");
    }
}
