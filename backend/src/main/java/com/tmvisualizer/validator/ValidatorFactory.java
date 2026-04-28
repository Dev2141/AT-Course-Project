package com.tmvisualizer.validator;

public class ValidatorFactory {

    public static LanguageValidator getValidator(String language) {
        String normalized = normalize(language);

        if (normalized.contains("a^nb^nc^n") || normalized.contains("anbncn")) {
            return new AnBnCnValidator();
        }
        if (normalized.contains("a^nb^n") || normalized.contains("anbn")) {
            return new AnBnValidator();
        }
        if (normalized.contains("equal01") || normalized.contains("equal0s") || normalized.contains("equal1s") || normalized.contains("0sand1s")) {
            return new Equal01Validator();
        }
        if (normalized.contains("a^nb^m") || normalized.contains("anbm")) {
            return new AnBmValidator();
        }
        if (normalized.contains("palindrome")) {
            return new PalindromeValidator();
        }
        if (normalized.contains("anystring") || normalized.contains("allstrings") || normalized.contains("custom")) {
            return new AnyStringValidator();
        }

        throw new IllegalArgumentException("Unsupported language validator: " + language);
    }

    private static String normalize(String language) {
        if (language == null) {
            return "";
        }
        String lowered = language.toLowerCase();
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
