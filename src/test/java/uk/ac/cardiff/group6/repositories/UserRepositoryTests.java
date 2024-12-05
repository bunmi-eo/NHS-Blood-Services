package uk.ac.cardiff.group6.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD) // Load test data
@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD) // Clean up after tests

public class UserRepositoryTests {

    @Autowired
    private UserRepository userRepository;


    @Test
    public void testSearchByName() {


        // When
        List<UsersTableModel> result = userRepository.searchByName("John");

        // Then
        assertThat(result).isNotEmpty();
        assertThat(result.get(0).getName()).isEqualTo("John");
    }

    @Test
    public void testSearchByName_NoResults() {


        // When
        List<UsersTableModel> result = userRepository.searchByName("Wayne");

        // Then
        assertThat(result).isEmpty();
    }
}
/*As a user
I want to have a dashboard where I am sent after login
So that I can see what questionnaires I can do and the last time I filled it out

Front-end
Design and implement an easy to read/use layout that displays what forms the user can fill out
        Task actions

      Convert to child item
     Delete



 Ensure the design leaves room for the web page to have additional forms added to it in the future
        Task actions

      Convert to child item
     Delete


Back-end




 Controller that serves as the template for the dashboard
        Task actions

      Convert to child item
     Delete



 Using thyme leaf (or javascript) load the time since the user last filled out the form onto the template
        Task actions

      Convert to child item
     Delete


Acceptance criteria




 Displays an easy-to-read dashboard with a link to the travel history questionnaire
        Task actions

      Convert to child item
     Delete



 Also displays the time since they last filled out the questionnaire form
        Task actions

      Convert to child item
     Delete



 Design of the web page allows for additional forms which may be added in the future for different things
        Task actions

      Convert to child item
     Delete



 Follows the general software architecture (outlined in documentation)
        Task actions

      Convert to child item
     Delete



 Unit tests have been written and pass
 */