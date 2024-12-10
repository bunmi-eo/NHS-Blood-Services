package uk.ac.cardiff.group6.logic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import uk.ac.cardiff.group6.models.datamodel.TravelResultsTableModel;
import uk.ac.cardiff.group6.repositories.TravelResultsRepository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD) // Load test data
@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD) // Clean up after tests
public class TravelResultsServiceTests {

    @Autowired
    private TravelResultsService travelResultsService;

    @Autowired
    private TravelResultsRepository travelResultsRepository;

    @Test
    public void testSaveTravelResult_CreateNewResult() {
        TravelResultsTableModel newTravelResult = new TravelResultsTableModel();
        newTravelResult.setUser(travelResultsRepository.findByUserId(1).get().getUser());
        newTravelResult.setDecision(1); // Example decision
        newTravelResult.setNotes("New decision notes");

        TravelResultsTableModel savedResult = travelResultsService.saveTravelResult(newTravelResult);

        assertThat(savedResult).isNotNull();
        assertThat(savedResult.getDecision()).isEqualTo(1);
        assertThat(savedResult.getNotes()).isEqualTo("New decision notes");
    }

    @Test
    public void testSaveTravelResult_UpdateExistingResult() {
        TravelResultsTableModel updatedTravelResult = new TravelResultsTableModel();
        updatedTravelResult.setUser(travelResultsRepository.findByUserId(1).get().getUser());
        updatedTravelResult.setDecision(3); // New decision
        updatedTravelResult.setNotes("Updated notes");

        TravelResultsTableModel savedResult = travelResultsService.saveTravelResult(updatedTravelResult);

        assertThat(savedResult).isNotNull();
        assertThat(savedResult.getDecision()).isEqualTo(3);
        assertThat(savedResult.getNotes()).isEqualTo("Updated notes");
    }

    @Test
    public void testGetCurrentTravelResult_ExistingUser() {
        Optional<TravelResultsTableModel> travelResult = travelResultsService.getCurrentTravelResult(1);

        assertThat(travelResult).isPresent();
        assertThat(travelResult.get().getDecision()).isEqualTo(2);
        assertThat(travelResult.get().getNotes()).isEqualTo("Must have testing due to visiting Egypt");
    }

    @Test
    public void testGetCurrentTravelResult_NonExistentUser() {
        Optional<TravelResultsTableModel> travelResult = travelResultsService.getCurrentTravelResult(999);

        assertThat(travelResult).isNotPresent();
    }
}
