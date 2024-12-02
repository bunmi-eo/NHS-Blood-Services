package uk.ac.cardiff.group6.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import uk.ac.cardiff.group6.models.datamodel.DiseasesTableModel;
import uk.ac.cardiff.group6.repositories.DiseaseRepository;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest
public class DiseaseRepositoryTests {

    @Autowired
    private DiseaseRepository diseaseRepository;

    @Test
    public void testExistsByName() {
        // Arrange: Insert a test disease
        DiseasesTableModel disease = new DiseasesTableModel();
        disease.setName("Test Disease");
        disease.setCode("TEST123");
        disease.setDescription("A test disease");
        disease.setCreated(new java.sql.Date(System.currentTimeMillis()));
        diseaseRepository.save(disease);

        // Act & Assert: Verify existsByName works
        assertTrue(diseaseRepository.existsByName("Test Disease"), "existsByName should return true for existing name");
        assertFalse(diseaseRepository.existsByName("Nonexistent Disease"), "existsByName should return false for non-existing name");
    }

    @Test
    public void testExistsByCode() {
        // Arrange: Insert a test disease
        DiseasesTableModel disease = new DiseasesTableModel();
        disease.setName("Another Disease");
        disease.setCode("UNIQUE123");
        disease.setDescription("Another test disease");
        disease.setCreated(new java.sql.Date(System.currentTimeMillis()));
        diseaseRepository.save(disease);

        // Act & Assert: Verify existsByCode works
        assertTrue(diseaseRepository.existsByCode("UNIQUE123"), "existsByCode should return true for existing code");
        assertFalse(diseaseRepository.existsByCode("NONEXIST123"), "existsByCode should return false for non-existing code");
    }
}

