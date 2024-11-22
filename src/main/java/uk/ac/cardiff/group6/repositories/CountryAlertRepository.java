package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uk.ac.cardiff.group6.models.CountryAlert;

import java.util.List;

@Repository
public interface CountryAlertRepository extends JpaRepository<CountryAlert, Long> {
    List<CountryAlert> findByCountryCountryId(Long countryId);
}
