package com.tmvisualizer.validator;

public class AnBnValidator implements LanguageValidator {

    @Override
    public boolean validate(String input) {
        if (input == null) {
            return false;
        }

        int i = 0;
        while (i < input.length() && input.charAt(i) == 'a') {
            i++;
        }

        int countA = i;
        int countB = 0;

        while (i < input.length() && input.charAt(i) == 'b') {
            i++;
            countB++;
        }

        return i == input.length() && countA == countB;
    }

    @Override
    public String getReason(boolean result) {
        return result ? "Valid a^n b^n" : "Invalid a^n b^n pattern";
    }
}
