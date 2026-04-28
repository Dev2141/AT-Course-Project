package com.tmvisualizer.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transition {
    private String currentState;
    private String readSymbol;
    private String nextState;
    private String writeSymbol;

    @JsonProperty("move")
    private String moveDirection;
}
