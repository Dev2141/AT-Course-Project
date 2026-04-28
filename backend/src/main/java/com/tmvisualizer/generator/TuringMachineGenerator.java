package com.tmvisualizer.generator;

import com.tmvisualizer.model.TuringMachine;

public interface TuringMachineGenerator {
    TuringMachine generate(String input);
    boolean validate(String input);
    String getValidationReason(String input);
    String getLanguageName();
}
