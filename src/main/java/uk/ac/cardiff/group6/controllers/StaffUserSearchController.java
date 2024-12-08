package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import uk.ac.cardiff.group6.logic.StaffUserSearchService;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class StaffUserSearchController {

    private final StaffUserSearchService staffUserSearchService;

    @Autowired
    public StaffUserSearchController(StaffUserSearchService staffUserSearchService) {
        this.staffUserSearchService = staffUserSearchService;
    }

    @GetMapping("/search/{name}")
    public List<UsersTableModel> searchUsersByName(@PathVariable String name) {
        return staffUserSearchService.searchUsersByName(name);
    }

    @GetMapping("/{id}")
    public UsersTableModel getUserById(@PathVariable Integer id) {
        return staffUserSearchService.getUserById(id);
    }
}

