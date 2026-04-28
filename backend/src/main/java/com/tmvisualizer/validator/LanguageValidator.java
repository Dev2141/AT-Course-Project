package com.tmvisualizer.validator;

public interface LanguageValidator {
    boolean validate(String input);
    String getReason(boolean result);
}
