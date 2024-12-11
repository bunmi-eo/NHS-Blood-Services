package uk.ac.cardiff.group6.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD) // Load test data
@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD) // Clean up after tests

public class UserRepositoryTests {

    @Autowired
    private UserRepository userRepository;

    @Test
    public void testFindByEmail() {
        // Check correct email is returned
        assertEquals("testing@cardiff.ac.uk", userRepository.findByEmail("testing@cardiff.ac.uk").getEmail());
    }

    @Test
    public void testSearchByName() {


        // When
        List<UsersTableModel> result = userRepository.searchByName("John Smith");

        // Then
        assertThat(result).isNotEmpty();
        assertThat(result.get(0).getName()).isEqualTo("John Smith");
    }

    @Test
    public void testSearchByName_NoResults() {


        // When
        List<UsersTableModel> result = userRepository.searchByName("Wayne");

        // Then
        assertThat(result).isEmpty();
    }
}
