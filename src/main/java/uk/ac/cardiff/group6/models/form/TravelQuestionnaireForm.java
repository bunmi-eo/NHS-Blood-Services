package uk.ac.cardiff.group6.models.form;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
public class TravelQuestionnaireForm {
    private List<TravelQuestionaire> data;

    @Data
    @AllArgsConstructor
    private class TravelQuestionaire {
        private String region;
        private LocalDate startDate;
        private LocalDate endDate;
    }
}
