package com.tmvisualizer.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TuringMachine {
    private List<State> states;
    private List<Transition> transitions;
    private List<Character> tape;
    private int headPosition;
    private String blankSymbol = "_";
}
