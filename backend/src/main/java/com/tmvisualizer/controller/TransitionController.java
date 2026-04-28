package com.tmvisualizer.controller;

import com.tmvisualizer.classifier.LanguageClassifier;
import com.tmvisualizer.model.TuringMachine;
import com.tmvisualizer.model.Transition;
import com.tmvisualizer.service.TMTemplateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tm")
@CrossOrigin(origins = "*")
public class TransitionController {

    private final TMTemplateService templateService;

    public TransitionController(TMTemplateService templateService) {
        this.templateService = templateService;
    }

    @GetMapping("/transitions")
    public ResponseEntity<List<Transition>> getTransitions(
            @RequestParam String language,
            @RequestParam String input) {

        if (language == null || language.isBlank() || input == null) {
            return ResponseEntity.badRequest().build();
        }

        String languageType = LanguageClassifier.classify(language, input);
        TuringMachine machine = templateService.buildMachine(languageType, input);
        return ResponseEntity.ok(machine.getTransitions());
    }
}
