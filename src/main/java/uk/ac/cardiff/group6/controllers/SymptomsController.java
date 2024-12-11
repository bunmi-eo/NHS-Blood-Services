package uk.ac.cardiff.group6.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;
import org.springframework.web.servlet.ModelAndView;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import uk.ac.cardiff.group6.logic.SymptomsService;
import uk.ac.cardiff.group6.models.datamodel.DiseaseSymptomsTableModel;
import uk.ac.cardiff.group6.models.datamodel.DiseasesTableModel;
import uk.ac.cardiff.group6.models.form.SymptomsForm;
import uk.ac.cardiff.group6.repositories.DiseasesRepository;
import uk.ac.cardiff.group6.repositories.SymptomsRepository;

import java.util.List;


@Controller
public class SymptomsController {

    private final SymptomsService symptomsService;
    private DiseasesRepository diseasesRepository;

    @Autowired
    public SymptomsController(SymptomsService symptomsService, DiseasesRepository diseasesRepository){
        this.symptomsService = symptomsService;
        this.diseasesRepository =diseasesRepository;
    }
    @GetMapping("/add")
    public String showAddSymptomForm(Model model) {
        // Fetch all diseases for the dropdown
        List<DiseasesTableModel> diseases = diseasesRepository.findAll();
        model.addAttribute("diseases", diseases);
        model.addAttribute("symptom", new DiseaseSymptomsTableModel()); // Empty object for the form
        return "symptoms"; // Render the form page
    }

    @PostMapping("/add")
    public String addSymptom(@ModelAttribute DiseaseSymptomsTableModel symptom, Model model) {
        // Check if symptom already exists
        if (symptomsService.existsByName(symptom.getSymptom())) {
            model.addAttribute("error", "This symptom already exists!");
            model.addAttribute("diseases", diseasesRepository.findAll());
            return "symptoms";
        }

        // Save the symptom
        symptomsService.save(symptom);
        return "redirect:/success"; // Redirect to success page
    }

    @GetMapping("/success")
    public String showSuccessPage() {
        return "success"; // Render a success page
    }






//
//    public SymptomsController(SymptomsRepository symptomsRepository, SymptomsService SymptomsService, SymptomsRepository symptomsRepository1, SymptomsService symptomsService) {
//        this.symptomsRepository = symptomsRepository1;
//        this.symptomsService = symptomsService;
//
//    }
//
//    @GetMapping("/symptoms/form")
//    public ModelAndView getSymptomsForm(){
//        ModelAndView modelAndView = new ModelAndView("symptoms");
//        modelAndView.addObject("symptoms", new SymptomsForm());
//        return modelAndView;
//    }
//
//    @PostMapping("/symptoms/form")
//    public String submitForm(@Valid @ModelAttribute SymptomsForm symptomsForm, BindingResult bindingResult){
//
//        DiseasesTableModel diseasesEntity = this.getDiseasesTableModel(symptomsForm,new DiseasesTableModel());
//        //DiseaseSymptomsTableModel diseasesEntity = new DiseaseSymptomsTableModel();
//        //symptomsService.save(diseasesEntity);
//        return "symptoms";
//    }
//
//    private DiseasesTableModel getDiseasesTableModel(SymptomsForm symptomsForm, DiseasesTableModel diseasesTableModel) {
//    return new DiseasesTableModel();}
//
//    private DiseaseSymptomsTableModel getDiseaseSymptomsTableModel(
//            SymptomsForm symptomsForm,
//            DiseasesTableModel disease
//    ) {
//        return new DiseaseSymptomsTableModel(
//                0,  // diseaseSymptomId
//                disease,  // disease (foreign key reference)
//                symptomsForm.getSymptoms()  // symptom
//        );
//    }
}
