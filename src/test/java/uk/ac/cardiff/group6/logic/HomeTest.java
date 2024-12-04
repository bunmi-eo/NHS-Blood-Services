package uk.ac.cardiff.group6.logic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class HomeTest {
        @Autowired
        private MockMvc mockMvc;

        @Test
        public void testHomePage() throws Exception {
                mockMvc.perform(get("/home"))
                        .andExpect(status().isOk()) // This that the response status is 200 OK
                        .andExpect(view().name("home")) // Then that the view name is "home"
                        .andExpect(model().attributeExists("message")) // Then that the model contains the "message" attribute
                        .andExpect(model().attribute("message", "This is the  home page")); // And this will check the value of the "message" attribute
        }

        @Test
        public void testTravelQuestionnairePage() throws Exception {
                mockMvc.perform(get("/screening/questionnaire/travel"))
                        .andExpect(status().isOk()) // This will check that the response status is 200 OK
                        .andExpect(view().name("home")) // Then this will check that the view name is "home"
                        .andExpect(model().attributeExists("message")) // Then this will check  that the model contains the "message" attribute
                        .andExpect(model().attribute("message", "This is the travel questionnaire page")); // And this will check the value of the "message" attribute
        }
}

