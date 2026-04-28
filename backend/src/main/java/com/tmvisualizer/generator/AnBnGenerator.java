package com.tmvisualizer.generator;

import com.tmvisualizer.model.State;
import com.tmvisualizer.model.TuringMachine;
import com.tmvisualizer.model.Transition;

import java.util.List;

public class AnBnGenerator extends BaseTuringMachineGenerator {

    private static final String BLANK = "Δ";

    @Override
    public TuringMachine generate(String input) {
        List<State> states = List.of(
                new State("q0", true, false),
                new State("q1", false, false),
                new State("q2", false, false),
                new State("q3", false, false),
                new State("qH", false, true),
                new State("qR", false, false)
        );

        List<Transition> transitions = List.of(
                new Transition("q0", "a", "q1", "X", "R"),
                new Transition("q0", "X", "q0", "X", "R"),
                new Transition("q0", "Y", "q3", "Y", "R"),
                new Transition("q0", BLANK, "q3", BLANK, "R"),

                new Transition("q1", "a", "q1", "a", "R"),
                new Transition("q1", "X", "q1", "X", "R"),
                new Transition("q1", "Y", "q1", "Y", "R"),
                new Transition("q1", "b", "q2", "Y", "L"),
                new Transition("q1", BLANK, "qR", BLANK, "R"),

                new Transition("q2", "a", "q2", "a", "L"),
                new Transition("q2", "Y", "q2", "Y", "L"),
                new Transition("q2", "X", "q0", "X", "R"),
                new Transition("q2", BLANK, "qR", BLANK, "R"),

                new Transition("q3", "Y", "q3", "Y", "R"),
                new Transition("q3", BLANK, "qH", BLANK, "L"),
                new Transition("q3", "a", "qR", "a", "R"),
                new Transition("q3", "b", "qR", "b", "R"),
                new Transition("q3", "X", "qR", "X", "R")
        );

        return buildMachine(states, transitions, input, BLANK);
    }

    @Override
    public boolean validate(String input) {
        if (input == null) {
            return false;
        }
        if (!input.matches("^(a*b*)$")) {
            return false;
        }
        long aCount = input.chars().filter(ch -> ch == 'a').count();
        long bCount = input.chars().filter(ch -> ch == 'b').count();
        return input.equals("") || (aCount + bCount == input.length() && input.matches("^a*b*$") && aCount == bCount);
    }

    @Override
    public String getValidationReason(String input) {
        if (input == null) {
            return "Invalid input";
        }
        if (!input.matches("^(a*b*)$")) {
            return "Invalid pattern: only a's followed by b's are allowed";
        }
        long aCount = input.chars().filter(ch -> ch == 'a').count();
        long bCount = input.chars().filter(ch -> ch == 'b').count();
        if (aCount != bCount) {
            return "Invalid a^n b^n pattern: unequal counts of a and b";
        }
        return "Valid a^n b^n string";
    }

    @Override
    public String getLanguageName() {
        return "a^n b^n";
    }
}
