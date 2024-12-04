
package uk.ac.cardiff.group6.models.form;

//import jakarta.validation.constraints.NotEmpty;
import lombok.*;
import lombok.AllArgsConstructor;

//@Entity
@Getter
@Data
@AllArgsConstructor
public class AlertForm {

    private String alertName;
    private String selectionType;
    private String countryId;
    private String regionId;
    private String message;
    //@NotEmpty(message = "The name cannot be empty")
    private Boolean ongoingAlert;

    public AlertForm() {
    }

}


