package com.tmvisualizer.service;

import com.tmvisualizer.classifier.LanguageClassifier;
import com.tmvisualizer.model.State;
import com.tmvisualizer.model.TuringMachine;
import com.tmvisualizer.model.Transition;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class TMTemplateService {

    private static final String BLANK = "Δ";

    public TuringMachine buildMachine(String languageHint, String input) {
        String languageType = LanguageClassifier.classify(languageHint, input);
        switch (languageType) {
            case "ANBN":
                return buildAnBnMachine(input);
            case "ANBNCN":
                return buildAnBnCnMachine(input);
            case "PALINDROME":
                return buildPalindromeMachine(input);
            case "EQUAL01":
                return buildEqual01Machine(input);
            case "ANBM":
                return buildAnBmMachine(input);
            case "CUSTOM":
            default:
                return buildGenericMachine(input);
        }
    }

    private TuringMachine buildAnBnMachine(String input) {
        List<State> states = List.of(
                new State("q0", true, false),
                new State("q1", false, false),
                new State("q2", false, false),
                new State("qH", false, true),
                new State("qR", false, false)
        );

        List<Transition> transitions = List.of(
                new Transition("q0", "a", "q1", "X", "R"),
                new Transition("q0", "X", "q0", "X", "R"),
                new Transition("q0", "Y", "q0", "Y", "R"),
                new Transition("q0", "b", "qR", "b", "R"),
                new Transition("q0", BLANK, "qH", BLANK, "R"),

                new Transition("q1", "a", "q1", "a", "R"),
                new Transition("q1", "X", "q1", "X", "R"),
                new Transition("q1", "Y", "q1", "Y", "R"),
                new Transition("q1", "b", "q2", "Y", "L"),
                new Transition("q1", BLANK, "qR", BLANK, "R"),

                new Transition("q2", "a", "q2", "a", "L"),
                new Transition("q2", "X", "q0", "X", "R"),
                new Transition("q2", "Y", "q2", "Y", "L"),
                new Transition("q2", BLANK, "qR", BLANK, "R")
        );

        return buildMachine(states, transitions, input);
    }

    private TuringMachine buildAnBmMachine(String input) {
        List<State> states = List.of(
                new State("q0", true, false),
                new State("q1", false, false),
                new State("qH", false, true),
                new State("qR", false, false)
        );

        List<Transition> transitions = List.of(
                new Transition("q0", "a", "q0", "a", "R"),
                new Transition("q0", "b", "q1", "b", "R"),
                new Transition("q0", BLANK, "qH", BLANK, "R"),

                new Transition("q1", "b", "q1", "b", "R"),
                new Transition("q1", "a", "qR", "a", "R"),
                new Transition("q1", BLANK, "qH", BLANK, "R")
        );

        return buildMachine(states, transitions, input);
    }

    private TuringMachine buildAnBnCnMachine(String input) {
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
                new Transition("q0", "Y", "q0", "Y", "R"),
                new Transition("q0", "Z", "q0", "Z", "R"),
                new Transition("q0", BLANK, "qH", BLANK, "R"),

                new Transition("q1", "a", "q1", "a", "R"),
                new Transition("q1", "X", "q1", "X", "R"),
                new Transition("q1", "Y", "q1", "Y", "R"),
                new Transition("q1", "Z", "q1", "Z", "R"),
                new Transition("q1", "b", "q2", "Y", "R"),
                new Transition("q1", BLANK, "qR", BLANK, "R"),

                new Transition("q2", "b", "q2", "b", "R"),
                new Transition("q2", "Y", "q2", "Y", "R"),
                new Transition("q2", "Z", "q2", "Z", "R"),
                new Transition("q2", "c", "q3", "Z", "L"),
                new Transition("q2", BLANK, "qR", BLANK, "R"),

                new Transition("q3", "a", "q3", "a", "L"),
                new Transition("q3", "b", "q3", "b", "L"),
                new Transition("q3", "c", "q3", "c", "L"),
                new Transition("q3", "X", "q3", "X", "L"),
                new Transition("q3", "Y", "q3", "Y", "L"),
                new Transition("q3", "Z", "q3", "Z", "L"),
                new Transition("q3", BLANK, "q0", BLANK, "R")
        );

        return buildMachine(states, transitions, input);
    }

    private TuringMachine buildPalindromeMachine(String input) {
        List<State> states = List.of(
                new State("q0", true, false),
                new State("q1", false, false),
                new State("q2", false, false),
                new State("q3", false, false),
                new State("q4", false, false),
                new State("q5", false, false),
                new State("q6", false, false),
                new State("qH", false, true),
                new State("qR", false, false)
        );

        List<Transition> transitions = List.of(
                new Transition("q0", "a", "q1", "X", "R"),
                new Transition("q0", "b", "q2", "Y", "R"),
                new Transition("q0", "X", "q0", "X", "R"),
                new Transition("q0", "Y", "q0", "Y", "R"),
                new Transition("q0", BLANK, "qH", BLANK, "R"),

                new Transition("q1", "a", "q1", "a", "R"),
                new Transition("q1", "b", "q1", "b", "R"),
                new Transition("q1", "X", "q1", "X", "R"),
                new Transition("q1", "Y", "q1", "Y", "R"),
                new Transition("q1", BLANK, "q3", BLANK, "L"),

                new Transition("q2", "a", "q2", "a", "R"),
                new Transition("q2", "b", "q2", "b", "R"),
                new Transition("q2", "X", "q2", "X", "R"),
                new Transition("q2", "Y", "q2", "Y", "R"),
                new Transition("q2", BLANK, "q4", BLANK, "L"),

                new Transition("q3", "a", "q5", "X", "L"),
                new Transition("q3", "b", "qR", "b", "R"),
                new Transition("q3", "X", "q3", "X", "L"),
                new Transition("q3", "Y", "q3", "Y", "L"),
                new Transition("q3", BLANK, "qH", BLANK, "R"),

                new Transition("q4", "b", "q6", "Y", "L"),
                new Transition("q4", "a", "qR", "a", "R"),
                new Transition("q4", "X", "q4", "X", "L"),
                new Transition("q4", "Y", "q4", "Y", "L"),
                new Transition("q4", BLANK, "qH", BLANK, "R"),

                new Transition("q5", "a", "q5", "a", "L"),
                new Transition("q5", "b", "q5", "b", "L"),
                new Transition("q5", "X", "q5", "X", "L"),
                new Transition("q5", "Y", "q5", "Y", "L"),
                new Transition("q5", BLANK, "q0", BLANK, "R"),

                new Transition("q6", "a", "q6", "a", "L"),
                new Transition("q6", "b", "q6", "b", "L"),
                new Transition("q6", "X", "q6", "X", "L"),
                new Transition("q6", "Y", "q6", "Y", "L"),
                new Transition("q6", BLANK, "q0", BLANK, "R")
        );

        return buildMachine(states, transitions, input);
    }

    private TuringMachine buildEqual01Machine(String input) {
        List<State> states = List.of(
                new State("q0", true, false),
                new State("q1", false, false),
                new State("q2", false, false),
                new State("q3", false, false),
                new State("qH", false, true),
                new State("qR", false, false)
        );

        List<Transition> transitions = List.of(
                new Transition("q0", "0", "q1", "X", "R"),
                new Transition("q0", "1", "q2", "Y", "R"),
                new Transition("q0", "X", "q0", "X", "R"),
                new Transition("q0", "Y", "q0", "Y", "R"),
                new Transition("q0", BLANK, "qH", BLANK, "R"),

                new Transition("q1", "0", "q1", "0", "R"),
                new Transition("q1", "X", "q1", "X", "R"),
                new Transition("q1", "Y", "q1", "Y", "R"),
                new Transition("q1", "1", "q3", "Y", "L"),
                new Transition("q1", BLANK, "qR", BLANK, "R"),

                new Transition("q2", "1", "q2", "1", "R"),
                new Transition("q2", "X", "q2", "X", "R"),
                new Transition("q2", "Y", "q2", "Y", "R"),
                new Transition("q2", "0", "q3", "X", "L"),
                new Transition("q2", BLANK, "qR", BLANK, "R"),

                new Transition("q3", "0", "q3", "0", "L"),
                new Transition("q3", "1", "q3", "1", "L"),
                new Transition("q3", "X", "q3", "X", "L"),
                new Transition("q3", "Y", "q3", "Y", "L"),
                new Transition("q3", BLANK, "q0", BLANK, "R")
        );

        return buildMachine(states, transitions, input);
    }

    private TuringMachine buildGenericMachine(String input) {
        Set<String> symbols = collectSymbols(input);
        List<State> states = List.of(
                new State("q0", true, false),
                new State("qH", false, true)
        );

        List<Transition> transitions = new ArrayList<>();
        for (String symbol : symbols) {
            transitions.add(new Transition("q0", symbol, "q0", symbol, "R"));
        }
        transitions.add(new Transition("q0", BLANK, "qH", BLANK, "R"));

        return buildMachine(states, transitions, input);
    }

    private TuringMachine buildMachine(List<State> states, List<Transition> transitions, String input) {
        return new TuringMachine(states, transitions, buildTape(input), 0, BLANK);
    }

    private List<Character> buildTape(String input) {
        List<Character> tape = new ArrayList<>();
        if (input != null) {
            for (char symbol : input.toCharArray()) {
                tape.add(symbol);
            }
        }
        return tape;
    }

    private Set<String> collectSymbols(String input) {
        Set<String> symbols = new HashSet<>();
        if (input != null) {
            for (char symbol : input.toCharArray()) {
                if (symbol != BLANK.charAt(0)) {
                    symbols.add(String.valueOf(symbol));
                }
            }
        }
        if (symbols.isEmpty()) {
            symbols.add("a");
        }
        return symbols;
    }
}
