package com.tmvisualizer.generator;

public class TMFactory {

    public static TuringMachineGenerator getGenerator(String language) {
        String normalized = normalize(language);

        if (normalized.contains("a^nb^nc^n") || normalized.contains("anbncn")) {
            return new AnBnCnGenerator();
        }
        if (normalized.contains("a^nb^n") || normalized.contains("anbn")) {
            return new AnBnGenerator();
        }
        if (normalized.contains("equal01") || normalized.contains("equal0s") || normalized.contains("equal1s") || normalized.contains("0sand1s")) {
            return new AnyStringGenerator();
        }
        if (normalized.contains("a^nb^m") || normalized.contains("anbm")) {
            return new AnBmGenerator();
        }
        if (normalized.contains("palindrome")) {
            return new PalindromeGenerator();
        }
        if (normalized.contains("anystring") || normalized.contains("allstrings") || normalized.contains("anystringpattern") || normalized.contains("custom")) {
            return new AnyStringGenerator();
        }

        throw new IllegalArgumentException("Unsupported language pattern: " + language);
    }

    private static String normalize(String pattern) {
        if (pattern == null) {
            return "";
        }
        String lowered = pattern.toLowerCase();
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
