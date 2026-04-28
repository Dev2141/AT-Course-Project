package com.tmvisualizer.generator;

import com.tmvisualizer.model.State;
import com.tmvisualizer.model.TuringMachine;
import com.tmvisualizer.model.Transition;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public abstract class BaseTuringMachineGenerator implements TuringMachineGenerator {

    protected List<Character> toCharacterList(String input, String blankSymbol) {
        List<Character> tape = new ArrayList<>();
        if (input != null) {
            for (char symbol : input.toCharArray()) {
                tape.add(symbol);
            }
        }
        if (tape.isEmpty()) {
            tape.add(blankSymbol.charAt(0));
        }
        return tape;
    }

    protected Set<String> getUniqueSymbols(String input, String blankSymbol) {
        Set<String> symbols = new LinkedHashSet<>();
        if (input != null) {
            for (char ch : input.toCharArray()) {
                String symbol = String.valueOf(ch);
                if (!symbol.equals(blankSymbol)) {
                    symbols.add(symbol);
                }
            }
        }
        return symbols;
    }

    protected String normalizePattern(String pattern) {
        if (pattern == null) {
            return "";
        }
        return pattern.toLowerCase().replaceAll("\\s+", "");
    }

    protected String chooseMarkerSymbol(String input, String blankSymbol) {
        String[] candidates = {"X", "Y", "Z", "@", "#", "%", "*"};
        Set<String> used = getUniqueSymbols(input, blankSymbol);
        for (String candidate : candidates) {
            if (!used.contains(candidate) && !candidate.equals(blankSymbol)) {
                return candidate;
            }
        }
        return "X";
    }

    protected TuringMachine buildMachine(List<State> states, List<Transition> transitions, String input, String blankSymbol) {
        return new TuringMachine(states, transitions, toCharacterList(input, blankSymbol), 0, blankSymbol);
    }

    @Override
    public boolean validate(String input) {
        return input != null;
    }

    @Override
    public String getValidationReason(String input) {
        return "Valid input";
    }

    @Override
    public String getLanguageName() {
        return "generic";
    }
}
