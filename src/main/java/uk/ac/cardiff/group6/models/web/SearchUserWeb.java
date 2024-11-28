package uk.ac.cardiff.group6.models.web;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchUserWeb {
    private Integer userId;
    private String name;
    private Long nhsNumber;

    public SearchUserWeb(Integer userId, String name, long nhsNumber) {
        this.userId = userId;
        this.name = name;
        this.nhsNumber = nhsNumber;
    }
}
