package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uk.ac.cardiff.group6.logic.FormService;

@RestController
@RequestMapping("/api")
public class DashboardApiController {

    @Autowired
    private FormService formService;

    @GetMapping("/forms/findLastFilledTravelHistory")
    public ResponseEntity<String> getLastFilledTravelHistory() {
        String lastTravelDate = formService.getLastTravelDateByUserId();
        return ResponseEntity.ok(lastTravelDate);
    }
}