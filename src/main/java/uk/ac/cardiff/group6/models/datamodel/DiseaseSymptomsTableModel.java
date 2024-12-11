package uk.ac.cardiff.group6.models.datamodel;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Disease symptoms data model.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "disease_symptoms")
public class DiseaseSymptomsTableModel {
    private @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Integer diseaseSymptomId;

    // Foreign key to the disease table
    @ManyToOne
    @JoinColumn(name = "diseaseId", referencedColumnName = "diseaseId")
    private DiseasesTableModel disease;

    private @Lob String symptom;
}
