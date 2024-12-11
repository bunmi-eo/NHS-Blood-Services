package uk.ac.cardiff.group6.models.form;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DiseaseAlertForm {
    @NotEmpty
    private String country;
    @NotEmpty
    private String region;
    @NotEmpty
    private String disease;
    @NotEmpty
    private String startDate;
    private String endDate;
}
