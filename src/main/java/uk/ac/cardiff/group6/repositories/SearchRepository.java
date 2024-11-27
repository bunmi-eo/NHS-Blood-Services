package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import uk.ac.cardiff.group6.models.datamodel.SearchTableModel;

import java.util.List;

@Repository
public interface SearchRepository extends JpaRepository<SearchTableModel, Integer> {

    @Query("SELECT DISTINCT s FROM SearchTableModel s WHERE s.name LIKE %:query%")
    List<SearchTableModel> searchByName(@Param("query") String query);
}