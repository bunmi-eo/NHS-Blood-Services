package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import uk.ac.cardiff.group6.models.datamodel.CountryTableModel;

import java.util.List;

/**
 * Country data repository.
 */
@Repository
public interface CountryRepository extends JpaRepository<CountryTableModel, Integer> {
    /**
     * Searches for a country by name.
     *
     * @param countryName The name of the country to search for
     * @return A list of countries with the given name
     */
    @Query("SELECT c FROM CountryTableModel c WHERE c.countryName LIKE %:countryName% ORDER BY c.countryName")
    List<CountryTableModel> searchCountryByName(String countryName);
}
