package com.tmvisualizer.validator;

public class AnBnCnValidator implements LanguageValidator {

    @Override
    public boolean validate(String input) {
        if (input == null) {
            return false;
        }

        int i = 0;

        int countA = 0;
        while (i < input.length() && input.charAt(i) == 'a') {
            countA++;
            i++;
        }

        int countB = 0;
        while (i < input.length() && input.charAt(i) == 'b') {
            countB++;
            i++;
        }

        int countC = 0;
        while (i < input.length() && input.charAt(i) == 'c') {
            countC++;
            i++;
        }

        return i == input.length() && countA == countB && countB == countC;
    }

    @Override
    public String getReason(boolean result) {
        return result ? "Valid a^n b^n c^n" : "Invalid a^n b^n c^n pattern";
    }
}
