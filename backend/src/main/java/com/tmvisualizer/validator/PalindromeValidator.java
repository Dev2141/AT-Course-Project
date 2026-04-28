package com.tmvisualizer.validator;

public class PalindromeValidator implements LanguageValidator {

    @Override
    public boolean validate(String input) {
        if (input == null) {
            return false;
        }
        int i = 0;
        int j = input.length() - 1;

        while (i < j) {
            if (input.charAt(i) != input.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    @Override
    public String getReason(boolean result) {
        return result ? "Valid palindrome" : "Not a palindrome";
    }
}
