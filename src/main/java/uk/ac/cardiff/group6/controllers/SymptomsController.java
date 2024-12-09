package uk.ac.cardiff.group6.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import uk.ac.cardiff.group6.logic.SymptomsService;
import uk.ac.cardiff.group6.models.datamodel.DiseaseSymptomsTableModel;
import uk.ac.cardiff.group6.models.datamodel.DiseasesTableModel;
import uk.ac.cardiff.group6.models.form.SymptomsForm;
import uk.ac.cardiff.group6.repositories.SymptomsRepository;


@Controller
public class SymptomsController {

    private final SymptomsRepository symptomsRepository;
    private final SymptomsService symptomsService;

    public SymptomsController(SymptomsRepository symptomsRepository, SymptomsService SymptomsService, SymptomsRepository symptomsRepository1, uk.ac.cardiff.group6.logic.SymptomsService symptomsService) {
        this.symptomsRepository = symptomsRepository1;
        this.symptomsService = symptomsService;

    }

    @GetMapping("/symptoms/form")
    public ModelAndView getSymptomsForm(){
        ModelAndView modelAndView = new ModelAndView("symptomsForm");
        modelAndView.addObject("symptomsForm", new SymptomsForm());
        return modelAndView;
    }

    @PostMapping("/symptoms/form")
    public String submitForm(@Valid @ModelAttribute SymptomsForm symptomsForm, BindingResult bindingResult){

        if (symptomsForm.getCode() != null && !symptomsForm.getCode().isEmpty() &&
                symptomsService.existsByCode(symptomsForm.getCode())) {
            bindingResult.rejectValue("code", "error.code", "A symptom with this SNOMED CT ID already exists.");
            return "symptoms";
        }

        DiseaseSymptomsTableModel symptomsEntity = this.getDiseaseSymptomsTableModel(symptomsForm,new DiseasesTableModel());
        symptomsService.save(symptomsEntity);
        return "redirect:/symptoms/form";
    }

    private DiseaseSymptomsTableModel getDiseaseSymptomsTableModel(
            SymptomsForm symptomsForm,
            DiseasesTableModel disease
    ) {
        return new DiseaseSymptomsTableModel(
                0,  // diseaseSymptomId
                disease,  // disease (foreign key reference)
                symptomsForm.getSymptoms()  // symptom
        );
    }
}
