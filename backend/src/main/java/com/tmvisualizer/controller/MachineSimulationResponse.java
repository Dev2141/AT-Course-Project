package com.tmvisualizer.controller;

import com.tmvisualizer.model.SimulationStep;
import com.tmvisualizer.model.TuringMachine;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MachineSimulationResponse {
    private TuringMachine machine;
    private List<SimulationStep> steps;
    private boolean accepted;
    private String reason;
    private String finalState;
    private List<Character> tape;
    private String languageType;
}
