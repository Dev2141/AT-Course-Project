package com.tmvisualizer.service;

import com.tmvisualizer.model.SimulationResult;
import com.tmvisualizer.model.SimulationStep;
import com.tmvisualizer.model.State;
import com.tmvisualizer.model.TuringMachine;
import com.tmvisualizer.model.Transition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

@Service
public class TuringMachineService {

    private static final Logger logger = LoggerFactory.getLogger(TuringMachineService.class);

    private static final int MAX_STEPS = 1000;
    private static final String DEFAULT_BLANK = "Δ";
    private final TuringMachineGeneratorService generatorService;

    public TuringMachineService(TuringMachineGeneratorService generatorService) {
        this.generatorService = generatorService;
    }

    public TuringMachine generateMachine(String input, String language) {
        return generatorService.generateMachine(input, language);
    }

    public SimulationResult simulateMachine(TuringMachine machine) {
        List<State> states = machine.getStates();
        String currentState = findStartState(machine);
        String blankSymbol = machine.getBlankSymbol() == null || machine.getBlankSymbol().isBlank()
                ? DEFAULT_BLANK
                : machine.getBlankSymbol();

        LinkedList<Character> tape = new LinkedList<>();
        if (machine.getTape() != null && !machine.getTape().isEmpty()) {
            tape.addAll(machine.getTape());
        }
        if (tape.isEmpty()) {
            tape.add(blankSymbol.charAt(0));
        }

        int head = Math.max(machine.getHeadPosition(), 0);
        List<SimulationStep> steps = new ArrayList<>();
        steps.add(buildStep(0, tape, head, currentState));
        boolean accepted = isAcceptState(currentState, states);

        for (int step = 1; step <= MAX_STEPS; step++) {
            if (head < 0) {
                tape.addFirst(blankSymbol.charAt(0));
                head = 0;
            }
            if (head >= tape.size()) {
                tape.add(blankSymbol.charAt(0));
            }

            char currentSymbol = tape.get(head);
            String activeState = currentState;
            Optional<Transition> transition = machine.getTransitions().stream()
                    .filter(t -> t.getCurrentState().equals(activeState) && t.getReadSymbol().equals(String.valueOf(currentSymbol)))
                    .findFirst();

            if (logger.isDebugEnabled()) {
                logger.debug("Before step {}: state={} head={} tape={}", step, currentState, head, buildTapeString(tape));
            }

            if (transition.isEmpty()) {
                accepted = isAcceptState(currentState, states);
                break;
            }

            Transition next = transition.get();
            if (next.getWriteSymbol() != null && !next.getWriteSymbol().isEmpty()) {
                tape.set(head, next.getWriteSymbol().charAt(0));
            }

            if ("R".equalsIgnoreCase(next.getMoveDirection())) {
                head++;
            } else if ("L".equalsIgnoreCase(next.getMoveDirection())) {
                head--;
            }

            currentState = next.getNextState();
            if (head < 0) {
                tape.addFirst(blankSymbol.charAt(0));
                head = 0;
            }
            if (head >= tape.size()) {
                tape.add(blankSymbol.charAt(0));
            }

            if (logger.isDebugEnabled()) {
                logger.debug("Applied transition: {} -> nextState={} write={} move={}; after tape={}", next, currentState, next.getWriteSymbol(), next.getMoveDirection(), buildTapeString(tape));
            }

            steps.add(buildStep(step, tape, head, currentState));
            if ("qR".equals(currentState)) {
                accepted = false;
                break;
            }
            if (isAcceptState(currentState, states)) {
                accepted = true;
                break;
            }
        }

        return new SimulationResult(new ArrayList<>(steps), accepted, currentState, new ArrayList<>(tape));
    }

    private String buildTapeString(LinkedList<Character> tape) {
        StringBuilder builder = new StringBuilder();
        for (Character c : tape) {
            builder.append(c == null ? '_' : c);
        }
        return builder.toString();
    }

    public boolean isAcceptState(TuringMachine machine, String stateName) {
        return machine.getStates().stream()
                .anyMatch(state -> state.getName().equals(stateName) && state.isAccept());
    }

    private String findStartState(TuringMachine machine) {
        return machine.getStates().stream()
                .filter(State::isStart)
                .findFirst()
                .map(State::getName)
                .orElseThrow(() -> new IllegalArgumentException("No start state defined"));
    }

    private boolean isAcceptState(String stateName, List<State> states) {
        return states.stream()
                .filter(state -> state.getName().equals(stateName))
                .anyMatch(State::isAccept);
    }

    private SimulationStep buildStep(int stepNumber, LinkedList<Character> tape, int headPosition, String activeState) {
        return new SimulationStep(new ArrayList<>(tape), headPosition, activeState, stepNumber);
    }
}
