package uk.ac.cardiff.group6.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.servlet.ModelAndView;
import uk.ac.cardiff.group6.repositories.DiseaseRepository;
import uk.ac.cardiff.group6.models.datamodel.DiseasesTableModel;

@Controller
public class DiseaseController {

    private final DiseaseRepository diseaseRepository;

    public DiseaseController(DiseaseRepository diseaseRepository) {
        this.diseaseRepository = diseaseRepository;
    }

    @GetMapping("/disease/form")
    public ModelAndView getDiseaseForm(){
        ModelAndView modelAndView = new ModelAndView("diseaseForm");
        modelAndView.addObject("disease", new DiseasesTableModel());
        return modelAndView;
    }

    @PostMapping("/disease/form")
    public String submitForm(@ModelAttribute DiseasesTableModel disease){
        diseaseRepository.save(disease);
        return "redirect:/disease/form";
    }
}
