package uk.ac.cardiff.group6.models.form;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Form model for the travel questionnaire.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TravelQuestionnaireForm {
    private List<TravelArea> data;

    /**
     * Travel area form model.
     */
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class TravelArea {
        private Integer countryId;
        private Integer regionId;
        private java.sql.Date startDate;
        private java.sql.Date endDate;
    }
}
