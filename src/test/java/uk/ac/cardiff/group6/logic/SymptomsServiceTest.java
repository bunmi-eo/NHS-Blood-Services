package uk.ac.cardiff.group6.logic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import uk.ac.cardiff.group6.models.datamodel.DiseaseSymptomsTableModel;
import uk.ac.cardiff.group6.repositories.SymptomsRepository;
import uk.ac.cardiff.group6.models.datamodel.DiseasesTableModel;



import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
public class SymptomsServiceTest {
    @Autowired
    private SymptomsService symptomsService;

    @Autowired
    private SymptomsRepository symptomsRepository;

    @Test
    public void insertNewSymptomTest() {
        // Insert a new symptom

        DiseasesTableModel diseasesTableModel =
                new DiseasesTableModel(
                        1,
                        1L,
                        "Name",
                        "Symptoms",
                        null);

                ;

        DiseaseSymptomsTableModel newSymptom = new DiseaseSymptomsTableModel(
                0,
                diseasesTableModel,
                "Test Symptom"

        );

                // Save the symptom using the service
        symptomsService.save(newSymptom);

        // Verify that the symptom was saved in the repository
        boolean exists = symptomsRepository.existsBySymptom("Test Symptom");
        assertTrue(exists, "The new symptom should exist in the database");
    }

   }