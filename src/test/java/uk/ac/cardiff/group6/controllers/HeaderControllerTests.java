package uk.ac.cardiff.group6.controllers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import uk.ac.cardiff.group6.logic.HeaderService;

import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

    @SpringBootTest
    @AutoConfigureMockMvc
    public class HeaderControllerTests {

        @Autowired
        private MockMvc mvc;

        @MockBean
        private HeaderService headerService;

        @BeforeEach
        void setup() {
            when(headerService.search(anyString())).thenReturn(Collections.emptyList());
        }

         // Test case where the query parameter is null
        @Test
        public void testSearchWithNullQuery() throws Exception {
            mvc.perform(get("/other-search"))
                    .andExpect(status().isOk())
                    .andExpect(view().name("headerSearchResults"))
                    .andExpect(model().attributeExists("error"))
                    .andExpect(model().attribute("error", "Please enter a search term."));
        }

        // Test case where the query parameter is empty
        @Test
        public void testSearchWithEmptyQuery() throws Exception {
            mvc.perform(get("/other-search").param("query", ""))
                    .andExpect(status().isOk())
                    .andExpect(view().name("headerSearchResults"))
                    .andExpect(model().attributeExists("error"))
                    .andExpect(model().attribute("error", "Please enter a search term."));
        }


        // Test case where the query is provided but the service returns no results
        @Test
        public void testSearchWithNoResults() throws Exception {
            when(headerService.search("nonexistent")).thenReturn(Collections.emptyList());

            mvc.perform(get("/other-search").param("query", "nonexistent"))
                    .andExpect(status().isOk())
                    .andExpect(view().name("headerSearchResults"))
                    .andExpect(model().attributeExists("query"))
                    .andExpect(model().attribute("query", "nonexistent"))
                    .andExpect(model().attributeExists("message"))
                    .andExpect(model().attribute("message", "No results found for 'nonexistent'."));
        }

         // Test case where the query is provided and the service returns some results
        @Test
        public void testSearchWithResults() throws Exception {
            List<String> mockResults = List.of("Result 1", "Result 2", "Result 3");
            when(headerService.search("disease")).thenReturn(mockResults);

            mvc.perform(get("/other-search").param("query", "disease"))
                    .andExpect(status().isOk())
                    .andExpect(view().name("headerSearchResults"))
                    .andExpect(model().attributeExists("query"))
                    .andExpect(model().attribute("query", "disease"))
                    .andExpect(model().attributeExists("results"))
                    .andExpect(model().attribute("results", mockResults));
        }
    }
