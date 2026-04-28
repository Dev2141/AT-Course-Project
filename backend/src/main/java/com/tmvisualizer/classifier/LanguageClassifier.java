package com.tmvisualizer.classifier;

import java.util.Locale;

public class LanguageClassifier {

    public static String classify(String languageHint, String input) {
        String normalizedHint = normalize(languageHint);
        String normalizedInput = normalize(input);

        if (normalizedHint.contains("a^nb^nc^n") || normalizedHint.contains("anbncn")) {
            return "ANBNCN";
        }
        if (normalizedHint.contains("a^nb^n") || normalizedHint.contains("anbn")) {
            return "ANBN";
        }
        if (normalizedHint.contains("a^nb^m") || normalizedHint.contains("anbm")) {
            return "ANBM";
        }
        if (normalizedHint.contains("palindrome")) {
            return "PALINDROME";
        }
        if (normalizedHint.contains("equal01")
            || normalizedHint.contains("equal0s")
            || normalizedHint.contains("equal1s")
            || normalizedHint.contains("0sand1s")) {
            return "EQUAL01";
        }

        if (normalizedInput == null || normalizedInput.isBlank()) {
            return "CUSTOM";
        }

        if (isEqual01(normalizedInput)) {
            return "EQUAL01";
        }
        if (isAnBnCn(normalizedInput)) {
            return "ANBNCN";
        }
        if (isAnBn(normalizedInput)) {
            return "ANBN";
        }
        if (isPalindrome(normalizedInput)) {
            return "PALINDROME";
        }

        return "CUSTOM";
    }

    private static boolean isAnBn(String input) {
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
            countB++;
            i++;
        }
        return i == input.length() && countA == countB;
    }

    private static boolean isAnBnCn(String input) {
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
        return i == input.length() && countA == countB && countB == countC && countA > 0;
    }

    private static boolean isPalindrome(String input) {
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
        return input.length() > 0;
    }

    private static boolean isEqual01(String input) {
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

    private static String normalize(String value) {
        if (value == null) {
            return "";
        }
        String lowered = value.toLowerCase(Locale.ROOT);
        String expanded = expandSuperscripts(lowered);
        return expanded.replaceAll("\\s+", "");
    }

    private static String expandSuperscripts(String value) {
        StringBuilder out = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char ch = value.charAt(i);
            switch (ch) {
                case '\u207F':
                    out.append("^n");
                    break;
                case '\u1D50':
                    out.append("^m");
                    break;
                case '\u1D4F':
                    out.append("^k");
                    break;
                case '\u2071':
                    out.append("^i");
                    break;
                case '\u1D3F':
                    out.append("^r");
                    break;
                case '\u2070':
                    out.append("^0");
                    break;
                case '\u00B9':
                    out.append("^1");
                    break;
                case '\u00B2':
                    out.append("^2");
                    break;
                case '\u00B3':
                    out.append("^3");
                    break;
                case '\u2074':
                    out.append("^4");
                    break;
                case '\u2075':
                    out.append("^5");
                    break;
                case '\u2076':
                    out.append("^6");
                    break;
                case '\u2077':
                    out.append("^7");
                    break;
                case '\u2078':
                    out.append("^8");
                    break;
                case '\u2079':
                    out.append("^9");
                    break;
                default:
                    out.append(ch);
            }
        }
        return out.toString();
    }
}
