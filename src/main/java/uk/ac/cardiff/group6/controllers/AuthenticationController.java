package uk.ac.cardiff.group6.controllers;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.servlet.ModelAndView;
import uk.ac.cardiff.group6.logic.AuthenticationService;
import uk.ac.cardiff.group6.models.form.DiseaseForm;
import uk.ac.cardiff.group6.models.form.LoginForm;

@Controller
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    @Autowired
    public AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @GetMapping("/login")
    public ModelAndView getLoginForm(HttpSession session){
        // Check if the user is already logged in
        if (session.getAttribute("email") != null) {
            // Redirect to the dashboard
            return new ModelAndView("redirect:/dashboard");
        }

        // Return the login page
        ModelAndView modelAndView = new ModelAndView("loginForm");
        modelAndView.addObject("loginForm", new LoginForm());
        return modelAndView;
    }

    @PostMapping("/login")
    public String postLoginForm(
            @Valid @ModelAttribute LoginForm body,
            BindingResult bindingResult,
            HttpSession session,
            Model model
    ) {
        // Check if the form has errors
        if (bindingResult.hasErrors()) {
            model.addAttribute("unauthorised", "Invalid email or password");
            return "Login";
        }

        // Authenticate the user
        if (authenticationService.authenticate(body)) {
            session.setAttribute("email", body.getEmail());
            return "redirect:/dashboard";
        }

        // Return the login page with an error
        model.addAttribute("unauthorised", "Invalid email or password");

        return "Login";
    }
}