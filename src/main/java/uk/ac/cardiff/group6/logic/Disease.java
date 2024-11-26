package uk.ac.cardiff.group6.logic;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Disease {
    private Long id;
    private String name;
    private String description;

    public Disease() {
        this(0L, "", "");
    }
}