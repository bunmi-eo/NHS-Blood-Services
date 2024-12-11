package uk.ac.cardiff.group6.logic;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import uk.ac.cardiff.group6.models.datamodel.DiseaseSymptomsTableModel;
import uk.ac.cardiff.group6.repositories.SymptomsRepository;
import uk.ac.cardiff.group6.logic.SymptomsService;

public class SymptomsServiceTest {

    // Mock SymptomsRepository
    @Mock
    private SymptomsRepository symptomsRepository;

    // Inject the mocks into SymptomsService
    @InjectMocks
    private SymptomsService symptomsService;

    // Initialize mocks before each test
    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this); // This initializes the mocks
    }

    // Test the save method
    @Test
    public void testSave() {
        // Given
        DiseaseSymptomsTableModel diseaseSymptoms = new DiseaseSymptomsTableModel();

        // When
        symptomsService.save(diseaseSymptoms);

        // Then
        // Verify that save() method was called on the repository
        verify(symptomsRepository, times(1)).save(diseaseSymptoms);
    }

    // Test the existsByName method when disease exists
    @Test
    public void testExistsByName_Exists() {
        // Given
        String symptomName = "Headache";
        when(symptomsRepository.existsBySymptom(symptomName)).thenReturn(true);

        // When
        boolean result = symptomsService.existsByName(symptomName);

        // Then
        assertTrue(result);  // Verify that it returns true when the symptom exists
        verify(symptomsRepository, times(1)).existsBySymptom(symptomName);
    }

    // Test the existsByName method when disease does not exist
    @Test
    public void testExistsByName_NotExists() {
        // Given
        String symptomName = "Fever";
        when(symptomsRepository.existsBySymptom(symptomName)).thenReturn(false);

        // When
        boolean result = symptomsService.existsByName(symptomName);

        // Then
        assertFalse(result);  // Verify that it returns false when the symptom does not exist
        verify(symptomsRepository, times(1)).existsBySymptom(symptomName);
    }
}
