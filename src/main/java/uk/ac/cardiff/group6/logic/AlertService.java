
 package uk.ac.cardiff.group6.logic;

 import org.springframework.beans.factory.annotation.Autowired;
 import org.springframework.stereotype.Service;

 import uk.ac.cardiff.group6.models.datamodel.*;
 import uk.ac.cardiff.group6.models.form.AlertForm;
 import uk.ac.cardiff.group6.repositories.*;

 @Service
 public class AlertService {
  private final AlertRepository alertRepository;


  @Autowired
  public AlertService(
          AlertRepository alertRepository,
          CountryRepository countryRepository,
          RegionsRepository regionsRepository,
          UserRepository userRepository
  ) {
   this.alertRepository = alertRepository;
   this.countryRepository = countryRepository;
   this.regionsRepository = regionsRepository;
   this.userRepository = userRepository;
  }

 }