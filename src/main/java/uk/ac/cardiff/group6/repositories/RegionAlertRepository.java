package uk.ac.cardiff.group6.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import uk.ac.cardiff.group6.models.CountryAlert;
import uk.ac.cardiff.group6.models.RegionAlert;
import uk.ac.cardiff.group6.models.TravelHistory;


import java.util.List;

@Repository
public interface RegionAlertRepository extends JpaRepository<RegionAlert, Long> {
    List<RegionAlert> findByRegionRegionId(Long regionId);
}

