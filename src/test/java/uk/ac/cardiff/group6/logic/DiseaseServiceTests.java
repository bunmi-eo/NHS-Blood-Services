package uk.ac.cardiff.group6.logic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import uk.ac.cardiff.group6.models.datamodel.DiseasesTableModel;
import uk.ac.cardiff.group6.repositories.DiseaseRepository;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD) // Load test data
@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD) // Clean up after tests
public class DiseaseServiceTests {
    @Autowired
    private DiseaseService diseaseService;

    @Autowired
    private DiseaseRepository diseaseRepository;

    @Test
    public void insertNewDiseaseTest() {
        // Insert a new disease
        DiseasesTableModel newDisease = new DiseasesTableModel();
        newDisease.setName("Test Disease");
        newDisease.setDescription("Test Description");
        newDisease.setCode("TEST123");
        newDisease.setCreated(new java.sql.Date(System.currentTimeMillis()));

        // Save the disease using the service
        diseaseService.save(newDisease);

        // Verify that the disease was saved in the repository
        boolean exists = diseaseRepository.existsByName("Test Disease");
        assertTrue(exists, "The new disease should exist in the database");
    }

}
