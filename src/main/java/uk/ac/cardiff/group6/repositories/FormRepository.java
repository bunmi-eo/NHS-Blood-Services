package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import uk.ac.cardiff.group6.models.datamodel.;

import java.time.LocalDate;

@Repository
public interface FormRepository extends JpaRepository<Form, Integer> {

    @Query("SELECT MAX(f.filledDate) FROM Form f WHERE f.userId = :userId AND f.formType = 'TravelHistory'")
    LocalDate findLastFilledDateByUserId(Integer userId);
}
/*form is the table relating to this repo*/