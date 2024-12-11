package uk.ac.cardiff.group6.logic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;
import uk.ac.cardiff.group6.repositories.FormRepository;
import uk.ac.cardiff.group6.repositories.UserRepository;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class FormService {

    @Autowired
    private FormRepository formRepository;

    @Autowired
    private UserRepository userRepository;

    public String getLastTravelDateByUserId() {
        LocalDate lastFilledDate = formRepository.findLastTravelDateByUserId(1); // Example user ID
        if (lastFilledDate == null) {
            return "Never filled out";
        }
        long daysSinceLastFilled = ChronoUnit.DAYS.between(lastFilledDate, LocalDate.now());
        return daysSinceLastFilled + " days ago";
    }

    public UsersTableModel getFirstUser() {
        return userRepository.findById(1).orElse(null);
    }
}