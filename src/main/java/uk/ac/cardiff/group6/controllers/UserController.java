package uk.ac.cardiff.group6.controllers;

import org.springframework.http.ResponseEntity;
import uk.ac.cardiff.group6.logic.UserService;
import uk.ac.cardiff.group6.models.form.UserForm;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/create/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<String> addUser(@RequestBody UserForm userForm) {
        System.out.println("Received Payload: " + userForm);
        userService.addUser(userForm);
        return ResponseEntity.ok("User added successfully");
    }
}

