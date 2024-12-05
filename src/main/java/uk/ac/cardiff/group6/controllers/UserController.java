package uk.ac.cardiff.group6.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uk.ac.cardiff.group6.logic.UserService;
import uk.ac.cardiff.group6.models.form.UserForm;

@RestController
@RequestMapping("/api/create/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<String> addUser(@RequestBody UserForm userForm) {
        try {
            userService.addUser(userForm);
            return ResponseEntity.ok("User added successfully.");
        } catch (IllegalArgumentException e) {
            // Return a bad request response with the error message
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}
