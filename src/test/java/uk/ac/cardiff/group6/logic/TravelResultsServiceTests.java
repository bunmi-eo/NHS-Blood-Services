package uk.ac.cardiff.group6.logic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import uk.ac.cardiff.group6.models.datamodel.TravelResultsTableModel;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;
import uk.ac.cardiff.group6.repositories.TravelResultsRepository;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import static org.junit.jupiter.api.Assertions.*;

public class TravelResultsServiceTests {

    @InjectMocks
    private TravelResultsService travelResultsService;

    @Mock
    private TravelResultsRepository travelResultsRepository;

    private TravelResultsTableModel travelResultsModel;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        // Initialize test data
        travelResultsModel = new TravelResultsTableModel();
        travelResultsModel.setUser(new UsersTableModel());  // Assuming User is a model class
        travelResultsModel.setDecision(2);
        travelResultsModel.setNotes("Must have testing due to visiting Egypt");
    }

    @Test
    public void testSaveTravelResult_createNew() {
        // Arrange: No existing travel result for this user in the repository
        when(travelResultsRepository.findByUserId(1)).thenReturn(Optional.empty());
        when(travelResultsRepository.save(any(TravelResultsTableModel.class))).thenReturn(travelResultsModel);

        // Act: Call saveTravelResult method
        TravelResultsTableModel savedResult = travelResultsService.saveTravelResult(travelResultsModel);

        // Assert: Check that the result is saved correctly
        assertNotNull(savedResult);
        assertEquals(travelResultsModel.getUser().getUserId(), savedResult.getUser().getUserId());
        assertEquals(2, savedResult.getDecision());
        assertEquals("Must have testing due to visiting Egypt", savedResult.getNotes());

        // Verify that save method was called once
        verify(travelResultsRepository, times(1)).save(travelResultsModel);
    }

    @Test
    public void testGetCurrentTravelResult_found() {
        // Arrange: An existing travel result for this user
        TravelResultsTableModel existingResult = new TravelResultsTableModel();
        existingResult.setUser(new UsersTableModel());
        existingResult.setDecision(1);
        existingResult.setNotes("Old notes");

        when(travelResultsRepository.findByUserId(1)).thenReturn(Optional.of(existingResult));

        // Act: Call getCurrentTravelResult method
        Optional<TravelResultsTableModel> result = travelResultsService.getCurrentTravelResult(1);

        // Assert: Ensure the result is present and correct
        assertTrue(result.isPresent());
        assertEquals(1, result.get().getDecision());
        assertEquals("Old notes", result.get().getNotes());

        // Verify that findByUserId was called once
        verify(travelResultsRepository, times(1)).findByUserId(1);
    }

    @Test
    public void testGetCurrentTravelResult_notFound() {
        // Arrange: No travel result for this user
        when(travelResultsRepository.findByUserId(1)).thenReturn(Optional.empty());

        // Act: Call getCurrentTravelResult method
        Optional<TravelResultsTableModel> result = travelResultsService.getCurrentTravelResult(1);

        // Assert: Ensure no result is found
        assertFalse(result.isPresent());

        // Verify that findByUserId was called once
        verify(travelResultsRepository, times(1)).findByUserId(1);
    }
}
