package uk.ac.cardiff.group6.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import uk.ac.cardiff.group6.models.datamodel.DiseaseSymptomsTableModel;
import uk.ac.cardiff.group6.models.datamodel.DiseasesTableModel;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest
public class SymptomsRepositoryTest {
    @Autowired
    private SymptomsRepository symptomsRepository;

    @Test
    public void testExistsByCode() {
        DiseasesTableModel diseasesTableModel =
                new DiseasesTableModel(
                        1,
                        1L,
                        "Name",
                        "Symptoms",
                        null);

        ;

        DiseaseSymptomsTableModel symptom = new DiseaseSymptomsTableModel(
                0,  // diseaseSymptomId
                diseasesTableModel,  // disease (foreign key reference)
                "Test Symptom"  // symptom
        );
        symptomsRepository.save(symptom);

        // Act & Assert: Verify existsByCode works
        assertTrue(symptomsRepository.existsByCode("UNIQUE123"),
                "existsByCode should return true for existing code");

        assertFalse(symptomsRepository.existsByCode("NONEXIST123"),
                "existsByCode should return false for non-existing code");
    }
}

