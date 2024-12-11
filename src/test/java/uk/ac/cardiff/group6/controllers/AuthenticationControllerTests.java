package uk.ac.cardiff.group6.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import uk.ac.cardiff.group6.logic.AuthenticationService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD) // Load test data
@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD) // Clean up after tests
public class AuthenticationControllerTests {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthenticationService authenticationService; // Mock any dependencies

    @Test
    void testGetLoginForm() throws Exception {
        // Test getLoginForm
        mockMvc.perform(get("/login"))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("Login"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("loginForm"));

        // Test getLoginForm redirect, when user is already logged in
        mockMvc.perform(get("/login").sessionAttr("email", "test@cardiff.ac.uk"))
                .andExpect(status().is3xxRedirection());
    }

    @Test
    void testPostLoginForm() throws Exception {
        // Test postLoginForm, with no data
        mockMvc.perform(post("/login"))
            .andExpect(status().isOk())
            .andExpect(MockMvcResultMatchers.view().name("Login"))
            .andExpect(MockMvcResultMatchers.model().attributeExists("loginForm"))
            .andExpect(MockMvcResultMatchers.model().attributeExists("unauthorised"));

        // Test postLoginForm, with invalid email
        mockMvc.perform(post("/login")
            .param("email", "test1@cardiff.ac.uk")
            .param("password", "testPassword"))
            .andExpect(status().isOk())
            .andExpect(MockMvcResultMatchers.view().name("Login"))
            .andExpect(MockMvcResultMatchers.model().attributeExists("loginForm"))
            .andExpect(MockMvcResultMatchers.model().attributeExists("unauthorised"));

        // Test postLoginForm, with invalid password
        mockMvc.perform(post("/login")
                        .param("email", "testing@cardiff.ac.uk")
                        .param("password", "not a password"))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("Login"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("loginForm"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("unauthorised"));

        // Make the authenticationService.authenticate return true
        when(authenticationService.authenticate(any())).thenReturn(true);

        // Test postLoginForm, with valid email and password
        mockMvc.perform(post("/login")
                        .param("email", "janeD@cardiff.wales")
                        .param("password", "testPassword"))
                .andExpect(status().is3xxRedirection())
                .andExpect(MockMvcResultMatchers.request().sessionAttribute("email", "janeD@cardiff.wales"));
    }
}
