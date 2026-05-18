public class AsciiVigenere {

    public static String encrypt(String text, String key) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char textChar = text.charAt(i);
            char keyChar = key.charAt(i % key.length());

            if (textChar >= Constants.ASCII_START && textChar <= Constants.ASCII_END) {
                int encrypted = ((textChar - Constants.ASCII_START)
                        + (keyChar - Constants.ASCII_START))
                        % Constants.ASCII_RANGE
                        + Constants.ASCII_START;

                result.append((char) encrypted);
            } else {
                result.append(textChar);
            }
        }

        return result.toString();
    }

    public static String decrypt(String text, String key) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char textChar = text.charAt(i);
            char keyChar = key.charAt(i % key.length());

            if (textChar >= Constants.ASCII_START && textChar <= Constants.ASCII_END) {
                int decrypted = ((textChar - Constants.ASCII_START)
                        - (keyChar - Constants.ASCII_START)
                        + Constants.ASCII_RANGE)
                        % Constants.ASCII_RANGE
                        + Constants.ASCII_START;

                result.append((char) decrypted);
            } else {
                result.append(textChar);
            }
        }

        return result.toString();
    }
}