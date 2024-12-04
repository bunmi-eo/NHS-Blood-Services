package uk.ac.cardiff.group6.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {
    @GetMapping("/home")
    public ModelAndView home() {
        ModelAndView mv = new ModelAndView("home");
        mv.addObject("message", "This is the  home page");
        return mv;
    }

    @RequestMapping("/home")
    @Controller
    public static class Home {
        @RequestMapping(method = RequestMethod.GET)
        public String home() {
            return "home";
        }
    }

    @GetMapping("/screening/questionnaire/travel")
    public ModelAndView travelQuestionnaire() {
        ModelAndView mv = new ModelAndView("home");
        mv.addObject("message", "This is the travel questionnaire page");
        return mv;
    }

    @RequestMapping("/screening/questionnaire/travel")
    @Controller
    public static class TravelQuestionnaire {
        @RequestMapping(method = RequestMethod.GET)
        public String travelQuestionnaire() {
            return "screening/questionnaire/travel";
        }
    }

}
