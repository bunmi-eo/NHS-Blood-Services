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

/**
 * Controller for the authentication.
 */
@Controller
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    /**
     * Constructor for the authentication controller.
     * @param authenticationService The authentication service.
     */
    @Autowired
    public AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    /**
     * Method that facilitates the retrieval of the login form.
     * @param session The current session.
     * @return The model and view.
     */
    @GetMapping("/login")
    public ModelAndView getLoginForm(HttpSession session){
        // Check if the user is already logged in
        if (session.getAttribute("email") != null) {
            // Redirect to the dashboard
            return new ModelAndView("redirect:/dashboard");
        }

        // Return the login page
        ModelAndView modelAndView = new ModelAndView("Login");
        modelAndView.addObject("loginForm", new LoginForm());
        return modelAndView;
    }

    /**
     * Method that facilitates the submission of the login form.
     * @param body The login form.
     * @param bindingResult The binding result.
     * @param session The current session.
     * @param model The model.
     * @return The redirection to the dashboard or the login page with an error.
     */
    @PostMapping("/login")
    public String postLoginForm(
            @Valid @ModelAttribute LoginForm body,
            BindingResult bindingResult,
            HttpSession session,
            Model model
    ) {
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