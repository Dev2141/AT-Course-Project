package com.tmvisualizer.generator;

import com.tmvisualizer.model.State;
import com.tmvisualizer.model.TuringMachine;
import com.tmvisualizer.model.Transition;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class AnyStringGenerator extends BaseTuringMachineGenerator {

    private static final String BLANK = "Δ";

    @Override
    public TuringMachine generate(String input) {
        Set<String> symbols = getUniqueSymbols(input, BLANK);
        List<State> states = List.of(
                new State("q0", true, false),
                new State("qH", false, true)
        );

        List<Transition> transitions = new ArrayList<>();
        for (String symbol : symbols) {
            transitions.add(new Transition("q0", symbol, "q0", symbol, "R"));
        }
        transitions.add(new Transition("q0", BLANK, "qH", BLANK, "R"));

        return buildMachine(states, transitions, input, BLANK);
    }

    @Override
    public boolean validate(String input) {
        return input != null;
    }

    @Override
    public String getValidationReason(String input) {
        return "Valid any-string input";
    }

    @Override
    public String getLanguageName() {
        return "any string";
    }
}
