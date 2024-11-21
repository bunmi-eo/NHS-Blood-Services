package uk.ac.cardiff.group6;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"uk.ac.cardiff.group6.logic", "uk.ac.cardiff.group6.repositories", "uk.ac.cardiff.group6.controllers", "uk.ac.cardiff.group6.models"})
public class Group6Application {

    public static void main(String[] args) {
        SpringApplication.run(Group6Application.class, args);
    }

}
