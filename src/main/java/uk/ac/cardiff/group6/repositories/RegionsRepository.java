package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import uk.ac.cardiff.group6.models.datamodel.RegionsTableModel;

import java.util.List;

@Repository
public interface RegionsRepository extends JpaRepository<RegionsTableModel, Integer> {
    @Query("SELECT r.regionId, r.country.countryName FROM RegionsTableModel r WHERE r.country.countryName LIKE %:countryName% AND r.regionName = '*'")
    List<RegionsTableModel> searchMasterRegionByName(String countryName);
}
