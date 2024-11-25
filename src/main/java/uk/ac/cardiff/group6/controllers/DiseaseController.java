package uk.ac.cardiff.group6;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

@RestController
public class DiseaseController {


    @GetMapping("/Disease/add")
    public ModelAndView addDisease() {
        ModelAndView modelAndView = new ModelAndView("Disease/DiseaseForm");
        return modelAndView;
    }
}
