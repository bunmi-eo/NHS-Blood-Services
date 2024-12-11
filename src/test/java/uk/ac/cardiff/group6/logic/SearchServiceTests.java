package uk.ac.cardiff.group6.logic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.jdbc.Sql;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;
import uk.ac.cardiff.group6.repositories.UserRepository;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@SpringBootTest
@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD) // Load test data
@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD) // Clean up after tests

public class SearchServiceTests {

    @MockBean
    private UserRepository userRepository;

    @Autowired
    private SearchService searchService;

    @Test
    public void testSearchByName_ValidQuery() {
        UsersTableModel user = new UsersTableModel();
        user.setName("John");
        when(userRepository.searchByName("John")).thenReturn(Collections.singletonList(user));

        List<UsersTableModel> result = searchService.searchByName("John");
        assertThat(result).isNotEmpty();
        assertThat(result.get(0).getName()).isEqualTo("John");
    }

    @Test
    public void testSearchByName_NoResults() {
        when(userRepository.searchByName("NonExistentName")).thenReturn(Collections.emptyList());

        List<UsersTableModel> result = searchService.searchByName("NonExistentName");
        assertThat(result).isEmpty();
    }

    @Test
    public void testSearchByName_EmptyQuery() {
        when(userRepository.searchByName("")).thenReturn(Collections.emptyList());

        List<UsersTableModel> result = searchService.searchByName("");
        assertThat(result).isEmpty();
    }
}