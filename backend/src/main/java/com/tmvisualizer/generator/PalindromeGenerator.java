package com.tmvisualizer.generator;

import com.tmvisualizer.model.State;
import com.tmvisualizer.model.TuringMachine;
import com.tmvisualizer.model.Transition;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class PalindromeGenerator extends BaseTuringMachineGenerator {

    private static final String BLANK = "Δ";

    @Override
    public TuringMachine generate(String input) {
        String marker = chooseMarkerSymbol(input, BLANK);
        Set<String> symbols = getUniqueSymbols(input, BLANK);

        List<State> states = new ArrayList<>();
        states.add(new State("q0", true, false));
        states.add(new State("qH", false, true));
        states.add(new State("qR", false, false));

        List<Transition> transitions = new ArrayList<>();

        for (String symbol : symbols) {
            states.add(new State("q_check_" + symbol, false, false));
            transitions.add(new Transition("q0", symbol, "q_check_" + symbol, marker, "R"));
        }

        transitions.add(new Transition("q0", marker, "q0", marker, "R"));
        transitions.add(new Transition("q0", BLANK, "qH", BLANK, "R"));

        for (String symbol : symbols) {
            transitions.add(new Transition("q_check_" + symbol, marker, "q_check_" + symbol, marker, "R"));
            transitions.add(new Transition("q_check_" + symbol, symbol, "q_return", marker, "L"));
            transitions.add(new Transition("q_check_" + symbol, BLANK, "qH", BLANK, "L"));
            transitions.add(new Transition("q_check_" + symbol, marker, "q_return", marker, "L"));
            transitions.add(new Transition("q_check_" + symbol, getOppositeSymbol(symbol), "qR", getOppositeSymbol(symbol), "R"));
        }

        transitions.add(new Transition("q_return", marker, "q_return", marker, "L"));
        transitions.add(new Transition("q_return", BLANK, "q0", BLANK, "R"));

        return buildMachine(states, transitions, input, BLANK);
    }

    @Override
    public boolean validate(String input) {
        if (input == null) {
            return false;
        }
        return new StringBuilder(input).reverse().toString().equals(input);
    }

    @Override
    public String getValidationReason(String input) {
        if (input == null) {
            return "Invalid input";
        }
        if (!new StringBuilder(input).reverse().toString().equals(input)) {
            return "Invalid palindrome: the string must read the same forwards and backwards";
        }
        return "Valid palindrome";
    }

    @Override
    public String getLanguageName() {
        return "palindrome";
    }

    private String getOppositeSymbol(String symbol) {
        return symbol.equals("a") ? "b" : symbol.equals("b") ? "a" : symbol;
    }
}
