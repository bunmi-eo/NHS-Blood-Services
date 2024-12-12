package uk.ac.cardiff.group6.logic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import uk.ac.cardiff.group6.controllers.SymptomsController;
import uk.ac.cardiff.group6.logic.SymptomsService;
import uk.ac.cardiff.group6.models.datamodel.DiseaseSymptomsTableModel;
import uk.ac.cardiff.group6.models.datamodel.DiseasesTableModel;
import uk.ac.cardiff.group6.repositories.DiseasesRepository;
import uk.ac.cardiff.group6.repositories.SymptomsRepository;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.instanceOf;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SymptomsControllerTest {

    @Mock
    private SymptomsService symptomsService;

    @Mock
    private DiseasesRepository diseasesRepository;

    @InjectMocks
    private SymptomsController symptomsController;


    private MockMvc mockMvc;

    @BeforeEach
    public void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(symptomsController).build();
    }

    @Test
    public void testShowAddSymptomForm() throws Exception {
        // Mocking the response of diseasesRepository.findAll()
        DiseasesTableModel disease = new DiseasesTableModel();
        disease.setDiseaseId(1);
        disease.setName("HIV/AIDS");

        when(diseasesRepository.findAll()).thenReturn(Arrays.asList(disease));

        mockMvc.perform(get("/add"))
                .andExpect(status().isOk())
                .andExpect(view().name("symptoms"))
                .andExpect(model().attributeExists("diseases", "symptom"))
                .andExpect(model().attribute("diseases", hasSize(1)))
                .andExpect(model().attribute("symptom", instanceOf(DiseaseSymptomsTableModel.class)));

        verify(diseasesRepository, times(1)).findAll();
    }

    @Test
    public void testAddSymptom_Success() throws Exception {
        DiseaseSymptomsTableModel symptom = new DiseaseSymptomsTableModel();
        symptom.setSymptom("Fever");

        when(symptomsService.existsByName("Fever")).thenReturn(false);

        mockMvc.perform(post("/add")
                        .param("symptom", "Fever")
                        .param("diseaseId", "1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/success"));

        verify(symptomsService, times(1)).save(symptom);
        verify(symptomsService, times(1)).existsByName("Fever");
    }

    @Test
    public void testAddSymptom_AlreadyExists() throws Exception {
        DiseaseSymptomsTableModel symptom = new DiseaseSymptomsTableModel();
        symptom.setSymptom("Fever");

        when(symptomsService.existsByName("Fever")).thenReturn(true);
        when(diseasesRepository.findAll()).thenReturn(Arrays.asList(new DiseasesTableModel()));

        mockMvc.perform(post("/add")
                        .param("symptom", "Fever")
                        .param("diseaseId", "1"))
                .andExpect(status().isOk())
                .andExpect(view().name("symptoms"))
                .andExpect(model().attribute("error", "This symptom already exists!"));

        verify(symptomsService, times(1)).existsByName("Fever");
        verify(symptomsService, never()).save(symptom);
    }
}
/*    @Test
    public void testShowSuccessPage() throws Exception {
        mockMvc.perform(get("/success"))
                .andExpect(status().isOk())
                .andExpect(view().name("success"));
    }
}*/
