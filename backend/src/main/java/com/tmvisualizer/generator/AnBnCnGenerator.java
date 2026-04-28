package com.tmvisualizer.generator;

import com.tmvisualizer.model.State;
import com.tmvisualizer.model.TuringMachine;
import com.tmvisualizer.model.Transition;

import java.util.List;

public class AnBnCnGenerator extends BaseTuringMachineGenerator {

    private static final String BLANK = "Δ";

    @Override
    public TuringMachine generate(String input) {
        List<State> states = List.of(
                new State("q0", true, false),
                new State("q1", false, false),
                new State("q2", false, false),
                new State("q3", false, false),
                new State("q4", false, false),
                new State("qH", false, true),
                new State("qR", false, false)
        );

        List<Transition> transitions = List.of(
                new Transition("q0", "a", "q1", "X", "R"),
                new Transition("q0", "X", "q0", "X", "R"),
                new Transition("q0", "Y", "q0", "Y", "R"),
                new Transition("q0", "Z", "q0", "Z", "R"),
                new Transition("q0", BLANK, "q4", BLANK, "R"),

                new Transition("q1", "a", "q1", "a", "R"),
                new Transition("q1", "X", "q1", "X", "R"),
                new Transition("q1", "Y", "q1", "Y", "R"),
                new Transition("q1", "b", "q2", "Y", "R"),

                new Transition("q2", "b", "q2", "b", "R"),
                new Transition("q2", "Y", "q2", "Y", "R"),
                new Transition("q2", "Z", "q2", "Z", "R"),
                new Transition("q2", "c", "q3", "Z", "L"),

                new Transition("q3", "a", "q3", "a", "L"),
                new Transition("q3", "b", "q3", "b", "L"),
                new Transition("q3", "c", "q3", "c", "L"),
                new Transition("q3", "X", "q3", "X", "L"),
                new Transition("q3", "Y", "q3", "Y", "L"),
                new Transition("q3", "Z", "q3", "Z", "L"),
                new Transition("q3", BLANK, "q0", BLANK, "R"),

                new Transition("q4", "Y", "q4", "Y", "R"),
                new Transition("q4", "Z", "q4", "Z", "R"),
                new Transition("q4", BLANK, "qH", BLANK, "R"),
                new Transition("q4", "a", "qR", "a", "R"),
                new Transition("q4", "b", "qR", "b", "R"),
                new Transition("q4", "c", "qR", "c", "R")
        );

        return buildMachine(states, transitions, input, BLANK);
    }

    @Override
    public boolean validate(String input) {
        if (input == null) {
            return false;
        }
        if (!input.matches("^(a*b*c*)$")) {
            return false;
        }
        long aCount = input.chars().filter(ch -> ch == 'a').count();
        long bCount = input.chars().filter(ch -> ch == 'b').count();
        long cCount = input.chars().filter(ch -> ch == 'c').count();
        if (aCount + bCount + cCount != input.length()) {
            return false;
        }
        if (!input.matches("^a*b*c*$")) {
            return false;
        }
        return aCount == bCount && bCount == cCount;
    }

    @Override
    public String getValidationReason(String input) {
        if (input == null) {
            return "Invalid input";
        }
        if (!input.matches("^(a*b*c*)$")) {
            return "Invalid pattern: only a's followed by b's followed by c's are allowed";
        }
        long aCount = input.chars().filter(ch -> ch == 'a').count();
        long bCount = input.chars().filter(ch -> ch == 'b').count();
        long cCount = input.chars().filter(ch -> ch == 'c').count();
        if (!input.matches("^a*b*c*$")) {
            return "Invalid ordering for a^n b^n c^n";
        }
        if (aCount != bCount || bCount != cCount) {
            return "Invalid a^n b^n c^n pattern: counts of a, b, and c must match";
        }
        return "Valid a^n b^n c^n string";
    }

    @Override
    public String getLanguageName() {
        return "a^n b^n c^n";
    }
}
