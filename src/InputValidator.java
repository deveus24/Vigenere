public class InputValidator {

    public static void validateAlphabetModeKey(String key) {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Raktas negali būti tuščias.");
        }

        String cleanKey = cleanAlphabetKey(key);
        if (cleanKey.isEmpty()) {
            throw new IllegalArgumentException("Pagrindiniam režimui raktas turi turėti bent vieną raidę A-Z.");
        }
    }

    public static void validateAsciiModeKey(String key) {
        if (key == null || key.isEmpty()) {
            throw new IllegalArgumentException("Raktas negali būti tuščias.");
        }

        for (int i = 0; i < key.length(); i++) {
            char c = key.charAt(i);
            if (c < Constants.ASCII_START || c > Constants.ASCII_END) {
                throw new IllegalArgumentException("ASCII režimo raktas turi būti sudarytas iš simbolių intervale 32-126.");
            }
        }
    }

    public static String cleanAlphabetKey(String key) {
        StringBuilder cleanKey = new StringBuilder();

        for (int i = 0; i < key.length(); i++) {
            char c = Character.toUpperCase(key.charAt(i));
            if (isInAlphabet(c)) {
                cleanKey.append(c);
            }
        }

        return cleanKey.toString();
    }

    public static boolean isInAlphabet(char c) {
        for (char letter : Constants.ALPHABET) {
            if (letter == c) {
                return true;
            }
        }
        return false;
    }

    public static int getAlphabetIndex(char c) {
        for (int i = 0; i < Constants.ALPHABET.length; i++) {
            if (Constants.ALPHABET[i] == c) {
                return i;
            }
        }
        return -1;
    }
}