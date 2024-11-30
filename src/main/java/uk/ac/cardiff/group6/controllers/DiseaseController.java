package uk.ac.cardiff.group6.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import uk.ac.cardiff.group6.models.form.DiseaseForm;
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
        modelAndView.addObject("diseaseForm", new DiseaseForm());
        return modelAndView;
    }

    @PostMapping("/disease/form")
    public String submitForm(@Valid @ModelAttribute DiseaseForm diseaseForm, BindingResult bindingResult){
        // Check for duplicate disease name or SNOMED CT ID
        if (diseaseRepository.existsByName(diseaseForm.getName())) {
            bindingResult.rejectValue("name", "error.name", "A disease with this name already exists.");
        }
        if (diseaseRepository.existsByCode(diseaseForm.getCode())) {
            bindingResult.rejectValue("code", "error.code", "A disease with this SNOMED CT ID already exists.");
        }

        if (bindingResult.hasErrors()) {
            return "diseaseForm";
        }

        DiseasesTableModel diseaseEntity = new DiseasesTableModel();
        diseaseEntity.setDiseaseId(diseaseForm.getDiseaseId());
        diseaseEntity.setName(diseaseForm.getName());
        diseaseEntity.setDescription(diseaseForm.getDescription());
        diseaseEntity.setCode(diseaseForm.getCode());
        diseaseRepository.save(diseaseEntity);
        return "redirect:/disease/form";
    }
}
