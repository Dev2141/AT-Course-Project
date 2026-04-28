package com.tmvisualizer.validator;

public class Equal01Validator implements LanguageValidator {

    @Override
    public boolean validate(String input) {
        if (input == null || input.isBlank()) {
            return false;
        }
        int zeros = 0;
        int ones = 0;
        for (char ch : input.toCharArray()) {
            if (ch == '0') {
                zeros++;
            } else if (ch == '1') {
                ones++;
            } else {
                return false;
            }
        }
        return zeros == ones && zeros + ones > 0;
    }

    @Override
    public String getReason(boolean result) {
        return result ? "Valid equal 0s and 1s" : "Invalid equal 0s and 1s pattern";
    }
}
