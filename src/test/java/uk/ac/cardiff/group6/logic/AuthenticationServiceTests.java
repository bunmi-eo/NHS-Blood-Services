package uk.ac.cardiff.group6.logic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import uk.ac.cardiff.group6.models.form.LoginForm;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD) // Load test data
@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD) // Clean up after tests
public class AuthenticationServiceTests {
    @Autowired
    private AuthenticationService authenticationService;

    @Test
    void testAuthenticate() {
        // Test authentication, using user that does not exist
        assertEquals(false, authenticationService.authenticate(new LoginForm(
                "notauser@test.com", "notARealPassword"
        )));

        // Test authentication, using user that has a password that's null
        assertEquals(false, authenticationService.authenticate(new LoginForm(
                "testing@cardiff.ac.uk", "notARealPassword"
        )));

        // Test authentication, using user that has a password and salt
        assertEquals(true, authenticationService.authenticate(new LoginForm(
                "janeD@cardiff.wales", "testPassword"
        )));
    }

    @Test
    void testRegister() {
        // Test registration
        var result = authenticationService.Register("testPassword");
        assertEquals(2, result.size());
    }
}
