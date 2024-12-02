package uk.ac.cardiff.group6.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import uk.ac.cardiff.group6.logic.DiseaseService;
import uk.ac.cardiff.group6.models.form.DiseaseForm;
import uk.ac.cardiff.group6.repositories.DiseaseRepository;
import uk.ac.cardiff.group6.models.datamodel.DiseasesTableModel;

@Controller
public class DiseaseController {

    private final DiseaseRepository diseaseRepository;
    private final DiseaseService diseaseService;

    public DiseaseController(DiseaseRepository diseaseRepository, DiseaseService diseaseService) {
        
        this.diseaseRepository = diseaseRepository;
        this.diseaseService = diseaseService;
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
        if (diseaseService.existsByName(diseaseForm.getName())) {
            bindingResult.rejectValue("name", "error.name", "A disease with this name already exists.");
        }
        if (diseaseForm.getCode() != null && !diseaseForm.getCode().isEmpty() &&
                diseaseService.existsByCode(diseaseForm.getCode())) {
            bindingResult.rejectValue("code", "error.code", "A disease with this SNOMED CT ID already exists.");
        }

        if (bindingResult.hasErrors()) {
            bindingResult.getAllErrors().forEach(System.out::println);
            System.out.println("Validation errors detected. Returning to form.");
            return "diseaseForm";
        }

        // Log before saving
        System.out.println("Saving disease: " + diseaseForm);

        DiseasesTableModel diseaseEntity = this.getDiseasesTableModel(diseaseForm);
        diseaseService.save(diseaseEntity);
        System.out.println("Disease saved successfully.");
        return "redirect:/disease/form";
    }

    private  DiseasesTableModel getDiseasesTableModel(DiseaseForm diseaseForm) {
        DiseasesTableModel diseaseEntity = new DiseasesTableModel();
        diseaseEntity.setDiseaseId(diseaseForm.getDiseaseId());
        diseaseEntity.setName(diseaseForm.getName());
        diseaseEntity.setDescription(diseaseForm.getDescription());
        diseaseEntity.setCode(diseaseForm.getCode());
        diseaseEntity.setCreated(new java.sql.Date(System.currentTimeMillis()));
        return diseaseEntity;
    }
}
