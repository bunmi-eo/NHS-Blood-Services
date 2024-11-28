package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
        return modelAndView;
    }

    @PostMapping("/disease/form")
    public String submitForm(@RequestParam String name, @RequestParam String description) {
        DiseasesTableModel item = new DiseasesTableModel();
        item.setName(name);
        item.setDescription(description);
        diseaseRepository.save(item);
        return "redirect:/success";
    }
}
