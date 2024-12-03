package uk.ac.cardiff.group6.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StaffUserSearchPageController {

    @GetMapping("/screening/users/search")
    public String getUserSearchPage() {
        return "StaffUserSearch";  // Name of the HTML file without the extension
    }
}
