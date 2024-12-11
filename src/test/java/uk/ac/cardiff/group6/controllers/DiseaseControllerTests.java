package uk.ac.cardiff.group6.controllers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import uk.ac.cardiff.group6.logic.DiseaseService;

@SpringBootTest
@AutoConfigureMockMvc
@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
public class DiseaseControllerTests {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private DiseaseService diseaseService;

    @BeforeEach
    void setup() {
        when(diseaseService.existsByName(anyString())).thenReturn(false);
        when(diseaseService.existsByCode(anyString())).thenReturn(false);
    }

    // test case when the disease form is loaded
    @Test
    public void testGetDiseaseForm() throws Exception {
        mvc.perform(get("/disease/form"))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("diseaseForm"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("diseaseForm"));
    }

    // test case when the disease form is submitted
    @Test
    public void testPostDiseaseForm() throws Exception {
        mvc.perform(post("/disease/form").with(csrf())
                        .param("name", "Valid Disease Name")
                        .param("description", "A valid description")
                        .param("code", "123456"))
                .andExpect(status().is3xxRedirection())
                .andExpect(MockMvcResultMatchers.redirectedUrl("/disease/form"));
    }

    // test case when the disease 'name' is duplicate
    @Test
    public void testPostDiseaseFormWithDuplicateName() throws Exception {
        when(diseaseService.existsByName("Duplicate Name")).thenReturn(true); // Simulate duplicate disease name

        mvc.perform(post("/disease/form").with(csrf())
                        .param("name", "Duplicate Name") // This name is "duplicate" according to the mock
                        .param("description", "A valid description")
                        .param("code", "123456"))
                .andExpect(status().isOk()) // The page should reload with errors
                .andExpect(MockMvcResultMatchers.view().name("diseaseForm"))
                .andExpect(MockMvcResultMatchers.model().attributeHasFieldErrors("diseaseForm", "name"));
    }

    // test when the disease 'code' is duplicate
    @Test
    public void testPostDiseaseFormWithDuplicateCode() throws Exception {
        when(diseaseService.existsByCode("DUPLICATE123")).thenReturn(true);

        mvc.perform(post("/disease/form").with(csrf())
                        .param("name", "New Disease Name")
                        .param("description", "A valid description")
                        .param("code", "DUPLICATE123"))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("diseaseForm"))
                .andExpect(MockMvcResultMatchers.model().attributeHasFieldErrors("diseaseForm", "code"));
    }
}
