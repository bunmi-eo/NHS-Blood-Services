package uk.ac.cardiff.group6.models.datamodel;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Diseases data model.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "diseases")
public class DiseasesTableModel {
    private @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Integer diseaseId;
    private @Lob String code;
    private @Lob String name;
    private @Lob String description;
    private java.sql.Date created;
}
