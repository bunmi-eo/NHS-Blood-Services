package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import uk.ac.cardiff.group6.repositories.DiseaseRepository;
import uk.ac.cardiff.group6.logic.Disease;

@Controller
public class DiseaseController {

    @Autowired
    private DiseaseRepository diseaseRepository;

    @PostMapping("/Disease")
    public String submitForm(@RequestParam String name, @RequestParam String description) {
        Disease item = new Disease();
        item.setName(name);
        item.setDescription(description);
        diseaseRepository.save(item);
        return "redirect:/success";
    }
}
