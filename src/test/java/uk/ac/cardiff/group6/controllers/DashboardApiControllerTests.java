package uk.ac.cardiff.group6.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import uk.ac.cardiff.group6.Group6Application;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;

@SpringBootTest(classes = Group6Application.class)
@AutoConfigureMockMvc
@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD) // Load test data
@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD) // Clean up after tests
public class DashboardApiControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testGetDashboard_withFirstUser() throws Exception {
        mockMvc.perform(get("/dashboard"))
                .andExpect(status().isOk())
                .andExpect(view().name("dashboardTh"))
                .andExpect(model().attributeExists("firstUser"))
                .andExpect(model().attributeExists("lastFilledTravelHistory"));
    }

    @Test
    public void testGetDashboard_withoutFirstUser() throws Exception {
        mockMvc.perform(get("/dashboard"))
                .andExpect(status().isOk())
                .andExpect(view().name("dashboardTh"))
                .andExpect(model().attributeExists("firstUser"))
                .andExpect(model().attribute("lastFilledTravelHistory", "No travel history found"));
    }

    @Test
    public void testGetLastFilledTravelHistory() throws Exception {
        mockMvc.perform(get("/api/forms/findLastFilledTravelHistory"))
                .andExpect(status().isOk())
                .andExpect(view().name("2023-10-01"));
    }

    @Test
    public void testGetTravelHistory() throws Exception {
        mockMvc.perform(get("/travelHistory"))
                .andExpect(status().isOk())
                .andExpect(view().name("travelHistory"));
    }

    @Test
    public void testGetTravelQuestionnaire() throws Exception {
        mockMvc.perform(get("/travelquestionaire"))
                .andExpect(status().isOk())
                .andExpect(view().name("TravelQuestionnaire"));
    }
}