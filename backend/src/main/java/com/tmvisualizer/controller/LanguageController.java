package com.tmvisualizer.controller;

import com.tmvisualizer.classifier.LanguageClassifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/turing-machine")
@CrossOrigin(origins = "*")
public class LanguageController {

    @GetMapping("/classify")
    public ResponseEntity<Map<String, String>> classify(
            @RequestParam String input,
            @RequestParam String language) {
        if (input == null || language == null) {
            return ResponseEntity.badRequest().build();
        }
        String languageType = LanguageClassifier.classify(language, input);
        return ResponseEntity.ok(Map.of("languageType", languageType));
    }
}
