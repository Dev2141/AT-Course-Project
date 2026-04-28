package com.tmvisualizer.service;

import com.tmvisualizer.generator.TMFactory;
import com.tmvisualizer.generator.TuringMachineGenerator;
import com.tmvisualizer.model.TuringMachine;
import org.springframework.stereotype.Service;

@Service
public class TuringMachineGeneratorService {

    public TuringMachineGenerator getGenerator(String language) {
        if (language == null) {
            language = "";
        }
        return TMFactory.getGenerator(language);
    }

    public TuringMachine generateMachine(String input, String language) {
        return getGenerator(language).generate(input);
    }
}
