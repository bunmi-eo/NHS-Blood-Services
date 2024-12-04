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
public class SearchServiceTests {

    @MockBean
    private UserRepository userRepository;

    @Autowired
    private SearchService searchService;

    @Test
    public void testSearchByName_ValidQuery() {
        UsersTableModel user = new UsersTableModel();
        user.setName("John Doe");
        when(userRepository.searchByName("John Doe")).thenReturn(Collections.singletonList(user));

        List<UsersTableModel> result = searchService.searchByName("John Doe");
        assertThat(result).isNotEmpty();
        assertThat(result.get(0).getName()).isEqualTo("John Doe");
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