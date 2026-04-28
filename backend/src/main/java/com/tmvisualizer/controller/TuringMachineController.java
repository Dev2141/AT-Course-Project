package com.tmvisualizer.controller;

import com.tmvisualizer.classifier.LanguageClassifier;
import com.tmvisualizer.model.SimulationResult;
import com.tmvisualizer.model.TuringMachine;
import com.tmvisualizer.service.TMTemplateService;
import com.tmvisualizer.service.TuringMachineService;
import com.tmvisualizer.validator.LanguageValidator;
import com.tmvisualizer.validator.ValidatorFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/turing-machine")
@CrossOrigin(origins = "*")
public class TuringMachineController {

    private final TuringMachineService service;
    private final TMTemplateService templateService;

    public TuringMachineController(TuringMachineService service, TMTemplateService templateService) {
        this.service = service;
        this.templateService = templateService;
    }

    @PostMapping("/generate")
    public ResponseEntity<TuringMachine> generate(@RequestBody GenerateRequest request) {
        if (request == null
                || request.getInput() == null
                || request.getInput().isBlank()
                || request.getLanguage() == null
                || request.getLanguage().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        try {
            String languageType = LanguageClassifier.classify(request.getLanguage(), request.getInput());
            TuringMachine machine = templateService.buildMachine(languageType, request.getInput());
            return ResponseEntity.ok(machine);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/simulate")
    public ResponseEntity<MachineSimulationResponse> simulate(@RequestBody GenerateRequest request) {
        if (request == null
                || request.getInput() == null
                || request.getLanguage() == null
                || request.getLanguage().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        String languageType = LanguageClassifier.classify(request.getLanguage(), request.getInput());
        LanguageValidator validator;
        try {
            validator = ValidatorFactory.getValidator(languageType);
        } catch (IllegalArgumentException e) {
            validator = ValidatorFactory.getValidator("custom");
        }

        boolean accepted = validator.validate(request.getInput());
        String reason = "CUSTOM".equals(languageType)
                ? "Custom language detected — showing generalized TM"
                : validator.getReason(accepted);

        TuringMachine machine = templateService.buildMachine(languageType, request.getInput());
        SimulationResult result = service.simulateMachine(machine);
        result.setAccepted(accepted);

        MachineSimulationResponse response = new MachineSimulationResponse(
                machine,
                result.getSteps(),
                accepted,
                reason,
                result.getFinalState(),
                result.getFinalTape(),
                languageType
        );
        return ResponseEntity.ok(response);
    }
}
