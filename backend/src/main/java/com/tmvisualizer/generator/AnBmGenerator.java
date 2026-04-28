package com.tmvisualizer.generator;

import com.tmvisualizer.model.State;
import com.tmvisualizer.model.TuringMachine;
import com.tmvisualizer.model.Transition;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class AnBmGenerator extends BaseTuringMachineGenerator {

    private static final String BLANK = "Δ";

    @Override
    public TuringMachine generate(String input) {
        List<State> states = List.of(
                new State("q0", true, false),
                new State("q1", false, false),
                new State("qH", false, true),
                new State("qR", false, false)
        );

        Set<String> symbols = getUniqueSymbols(input, BLANK);
        List<Transition> transitions = new ArrayList<>();
        for (String symbol : symbols) {
            if (!symbol.equals(BLANK)) {
                if (symbol.equals("a")) {
                    transitions.add(new Transition("q0", "a", "q0", "a", "R"));
                    transitions.add(new Transition("q0", "b", "q1", "b", "R"));
                } else if (symbol.equals("b")) {
                    transitions.add(new Transition("q1", "b", "q1", "b", "R"));
                }
            }
        }
        transitions.add(new Transition("q0", BLANK, "qH", BLANK, "R"));
        transitions.add(new Transition("q1", BLANK, "qH", BLANK, "R"));
        transitions.add(new Transition("q0", "b", "q1", "b", "R"));

        return buildMachine(states, transitions, input, BLANK);
    }

    @Override
    public boolean validate(String input) {
        if (input == null) {
            return false;
        }
        return input.matches("^a*b*$");
    }

    @Override
    public String getValidationReason(String input) {
        if (input == null) {
            return "Invalid input";
        }
        if (!input.matches("^a*b*$")) {
            return "Invalid pattern: only a's followed by b's are allowed";
        }
        return "Valid a^n b^m string";
    }

    @Override
    public String getLanguageName() {
        return "a^n b^m";
    }
}
