package com.tmvisualizer.validator;

public class AnyStringValidator implements LanguageValidator {

    @Override
    public boolean validate(String input) {
        return input != null;
    }

    @Override
    public String getReason(boolean result) {
        return result ? "Valid any-string input" : "Invalid input";
    }
}
