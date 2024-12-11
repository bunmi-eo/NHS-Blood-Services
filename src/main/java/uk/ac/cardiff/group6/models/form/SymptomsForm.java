package uk.ac.cardiff.group6.models.form;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SymptomsForm {
    private Integer diseaseId;
    private Integer diseaseSymptomsId;
    private String symptoms;
}
