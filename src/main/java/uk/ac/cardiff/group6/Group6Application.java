package uk.ac.cardiff.group6;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * Main class for the application.
 */
@SpringBootApplication
@ComponentScan(basePackages = {
        "uk.ac.cardiff.group6.config",
        "uk.ac.cardiff.group6.logic",
        "uk.ac.cardiff.group6.repositories",
        "uk.ac.cardiff.group6.controllers",
        "uk.ac.cardiff.group6.models"
})
public class Group6Application {

    /**
     * Main method for the application.
     * @param args The arguments.
     */
    public static void main(String[] args) {
        SpringApplication.run(Group6Application.class, args);
    }

}
