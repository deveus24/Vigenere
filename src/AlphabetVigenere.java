public class AlphabetVigenere {

    public static String encrypt(String text, String key) {
        String cleanKey = InputValidator.cleanAlphabetKey(key);
        StringBuilder result = new StringBuilder();
        int keyIndex = 0;

        for (int i = 0; i < text.length(); i++) {
            char currentChar = text.charAt(i);

            if (Character.isLetter(currentChar) &&
                    InputValidator.isInAlphabet(Character.toUpperCase(currentChar))) {

                char keyChar = cleanKey.charAt(keyIndex % cleanKey.length());
                int textPos = InputValidator.getAlphabetIndex(Character.toUpperCase(currentChar));
                int keyPos = InputValidator.getAlphabetIndex(keyChar);

                int encryptedPos = (textPos + keyPos) % Constants.ALPHABET.length;
                char encryptedChar = Constants.ALPHABET[encryptedPos];

                if (Character.isLowerCase(currentChar)) {
                    encryptedChar = Character.toLowerCase(encryptedChar);
                }

                result.append(encryptedChar);
                keyIndex++;
            } else {
                result.append(currentChar);
            }
        }

        return result.toString();
    }

    public static String decrypt(String text, String key) {
        String cleanKey = InputValidator.cleanAlphabetKey(key);
        StringBuilder result = new StringBuilder();
        int keyIndex = 0;

        for (int i = 0; i < text.length(); i++) {
            char currentChar = text.charAt(i);

            if (Character.isLetter(currentChar) &&
                    InputValidator.isInAlphabet(Character.toUpperCase(currentChar))) {

                char keyChar = cleanKey.charAt(keyIndex % cleanKey.length());
                int textPos = InputValidator.getAlphabetIndex(Character.toUpperCase(currentChar));
                int keyPos = InputValidator.getAlphabetIndex(keyChar);

                int decryptedPos = (textPos - keyPos + Constants.ALPHABET.length) % Constants.ALPHABET.length;
                char decryptedChar = Constants.ALPHABET[decryptedPos];

                if (Character.isLowerCase(currentChar)) {
                    decryptedChar = Character.toLowerCase(decryptedChar);
                }

                result.append(decryptedChar);
                keyIndex++;
            } else {
                result.append(currentChar);
            }
        }

        return result.toString();
    }
}