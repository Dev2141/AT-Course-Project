package com.tmvisualizer.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SimulationResult {
    private List<SimulationStep> steps;
    private boolean accepted;
    private String finalState;
    private List<Character> finalTape;
}
