package uk.ac.cardiff.group6.logic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import uk.ac.cardiff.group6.models.datamodel.DiseasesTableModel;
import uk.ac.cardiff.group6.repositories.DiseaseRepository;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class DiseaseServiceTests {

    @InjectMocks
    private DiseaseService diseaseService;

    @Mock
    private DiseaseRepository diseaseRepository;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    // Test the save() method to ensure it calls the repository's save() method with the correct argument
    @Test
    public void testSave() {
        DiseasesTableModel disease = new DiseasesTableModel();
        disease.setName("Test Disease");
        diseaseService.save(disease);
        verify(diseaseRepository, times(1)).save(disease);
    }

     // Test the existsByName() method when the repository returns true
    @Test
    public void testExistsByNameReturnsTrue() {
        String testName = "Test Disease";
        when(diseaseRepository.existsByName(testName)).thenReturn(true);
        boolean result = diseaseService.existsByName(testName);
        assertTrue(result);
        verify(diseaseRepository, times(1)).existsByName(testName);
    }

    // Test the existsByName() method when the repository returns false
    @Test
    public void testExistsByNameReturnsFalse() {
        String testName = "Nonexistent Disease";
        when(diseaseRepository.existsByName(testName)).thenReturn(false);
        boolean result = diseaseService.existsByName(testName);
        assertFalse(result);
        verify(diseaseRepository, times(1)).existsByName(testName);
    }

    // Test the existsByCode() method when the repository returns true
    @Test
    public void testExistsByCodeReturnsTrue() {
        String testCode = "SNOMED123";
        when(diseaseRepository.existsByCode(testCode)).thenReturn(true);
        boolean result = diseaseService.existsByCode(testCode);
        assertTrue(result);
        verify(diseaseRepository, times(1)).existsByCode(testCode);
    }

    // Test the existsByCode() method when the repository returns false
    @Test
    public void testExistsByCodeReturnsFalse() {
        String testCode = "UNKNOWN_CODE";
        when(diseaseRepository.existsByCode(testCode)).thenReturn(false);
        boolean result = diseaseService.existsByCode(testCode);
        assertFalse(result);
        verify(diseaseRepository, times(1)).existsByCode(testCode);
    }
}
