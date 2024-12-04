
 package uk.ac.cardiff.group6.logic;

 import org.springframework.beans.factory.annotation.Autowired;
 import org.springframework.stereotype.Service;

 import uk.ac.cardiff.group6.models.form.AlertForm;
 import uk.ac.cardiff.group6.repositories.*;

 @Service
 public class AlertService {

  @Autowired
  public AlertService(AlertRepository alertRepository) {
   this.alertRepository = alertRepository;
  }
  public void save(AlertForm body) {
   alertRepository.save(body);
  }

  public boolean existsByName(String name) {
   return alertRepository.existsByName(name);
  }




 }





