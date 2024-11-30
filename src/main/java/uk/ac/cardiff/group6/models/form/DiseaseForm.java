package uk.ac.cardiff.group6.models.form;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DiseaseForm {
    private Integer diseaseId;
    private String code;
    @NotEmpty(message = "Disease Name is required")
    private String name;
    @NotEmpty(message = "Disease Description is required")
    private String description;
}
