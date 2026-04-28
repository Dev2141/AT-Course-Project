package com.tmvisualizer.validator;

public class AnBmValidator implements LanguageValidator {

    @Override
    public boolean validate(String input) {
        if (input == null) {
            return false;
        }

        int i = 0;
        while (i < input.length() && input.charAt(i) == 'a') {
            i++;
        }

        while (i < input.length() && input.charAt(i) == 'b') {
            i++;
        }

        return i == input.length();
    }

    @Override
    public String getReason(boolean result) {
        return result ? "Valid a^n b^m" : "Invalid a^n b^m pattern";
    }
}
