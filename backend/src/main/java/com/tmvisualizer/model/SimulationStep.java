package com.tmvisualizer.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SimulationStep {
    private List<Character> tapeSnapshot;
    private int headPosition;
    private String activeState;
    private int stepNumber;
}
