import java.util.Scanner;

public class Morse {

    // Using parallel String arrays instead of a Map for the dictionary
    private static final String[] MORSE_CODES = {
            ".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..", ".---",
            "-.-", ".-..", "--", "-.", "---", ".--.", "--.-", ".-.", "...", "-",
            "..-", "...-", ".--", "-..-", "-.--", "--..", "-----", ".----", "..---",
            "...--", "....-", ".....", "-....", "--...", "---..", "----."
    };

    private static final String[] ENGLISH_CHARS = {
            "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N",
            "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "0", "1",
            "2", "3", "4", "5", "6", "7", "8", "9"
    };

    /**
     * Decodes a single Morse code letter by searching the parallel arrays.
     */
    private static String getCharForMorse(String morseLetter) {
        for (int i = 0; i < MORSE_CODES.length; i++) {
            if (MORSE_CODES[i].equals(morseLetter)) {
                return ENGLISH_CHARS[i];
            }
        }
        return "?"; // Return '?' if the code isn't found
    }

    /**
     * Encodes a single English character into Morse code.
     */
    private static String getMorseForChar(char ch) {
        ch = Character.toUpperCase(ch);
        for (int i = 0; i < ENGLISH_CHARS.length; i++) {
            if (ENGLISH_CHARS[i].equals(String.valueOf(ch))) {
                return MORSE_CODES[i];
            }
        }
        return "?"; // Return '?' if the character isn't found
    }

    /**
     * Decodes a Morse code message using only String methods and loops.
     */
    public static String morseToText(String morseCode) {
        String finalMessage = "";
        String[] words = morseCode.trim().split(" / "); // Split into Morse words

        for (String morseWord : words) {
            String decodedWord = "";
            String[] morseLetters = morseWord.split(" "); // Split word into Morse letters

            for (String morseLetter : morseLetters) {
                decodedWord += getCharForMorse(morseLetter);
            }
            finalMessage += decodedWord + " "; // Add the decoded word and a space
        }
        return finalMessage.trim(); // Remove the final trailing space
    }

    /**
     * Encodes an English message into Morse code.
     */
    public static String textToMorse(String text) {
        String morseOutput = "";
        for (char c : text.toUpperCase().toCharArray()) {
            if (c == ' ') {
                morseOutput += " / "; // Separate words with " / "
            } else {
                String morseChar = getMorseForChar(c);
                if (!morseChar.equals("?")) {
                    morseOutput += morseChar + " "; // Separate letters with space
                }
            }
        }
        return morseOutput.trim();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ch = 0;

        while (ch != 3) {

            System.out.println("1. Decode Morse to Text");
            System.out.println("2. Encode Text to Morse");
            System.out.println("3. Exit");

            ch = sc.nextInt();
            sc.nextLine(); // consume leftover newline

            switch (ch) {
                case 1:
                    System.out.println("Enter the Morse code to decode:");
                    String morseInput = sc.nextLine();
                    System.out.println("Decoded Output: " + morseToText(morseInput));
                    break;

                case 2:
                    System.out.println("Enter the text to encode:");
                    String textInput = sc.nextLine();
                    System.out.println("Encoded Morse Output: " + textToMorse(textInput));
                    break;

                case 3:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }

        sc.close();
    }
}
