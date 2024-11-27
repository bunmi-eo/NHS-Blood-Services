package uk.ac.cardiff.group6.models.form;

//import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DiseaseForm {
    private Long disease_id;
    //@NotEmpty(message = "The name cannot be empty")
    private String name;
    private String description;

    public DiseaseForm() {
        this(0L, "", "");
    }
}
