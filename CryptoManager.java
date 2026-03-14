/**
 * This is a utility class that encrypts and decrypts a phrase using three
 * different approaches. 
 * 
 * The first approach is called the Vigenere Cipher.Vigenere encryption 
 * is a method of encrypting alphabetic text based on the letters of a keyword.
 * 
 * The second approach is Playfair Cipher. It encrypts two letters (a digraph) 
 * at a time instead of just one.
 * 
 * The third approach is Caesar Cipher. It is a simple replacement cypher. 
 * 
 * @author Huseyin Aygun
 * @version 8/3/2025
 */

public class CryptoManager { 

    private static final char LOWER_RANGE = ' ';
    private static final char UPPER_RANGE = '_';
    private static final int RANGE = UPPER_RANGE - LOWER_RANGE + 1;
    // Use 64-character matrix (8X8) for Playfair cipher  
    private static final String ALPHABET64 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!\"#$%&'()*+,-./:;<=>?@[\\]^_";

    public static boolean isStringInBounds(String plainText) {
        for (int i = 0; i < plainText.length(); i++) {
            if (!(plainText.charAt(i) >= LOWER_RANGE && plainText.charAt(i) <= UPPER_RANGE)) {
                return false;
            }
        }
        return true;
    }

	/**
	 * Vigenere Cipher is a method of encrypting alphabetic text 
	 * based on the letters of a keyword. It works as below:
	 * 		Choose a keyword (e.g., KEY).
	 * 		Repeat the keyword to match the length of the plaintext.
	 * 		Each letter in the plaintext is shifted by the position of the 
	 * 		corresponding letter in the keyword (A = 0, B = 1, ..., Z = 25).
	 */   

    public static String vigenereEncryption(String plainText, String key) {
         //to be implemented by students
        if (!isStringInBounds(plainText) || !isStringInBounds(key))
            return "The selected string is not in bounds, Try again.";
        String result = "";
        for (int i = 0; i < plainText.length(); i++) {
            char p = plainText.charAt(i);
            char k = key.charAt(i % key.length());
            int pIndex = p - LOWER_RANGE;
            int kIndex = k - LOWER_RANGE;
            int encryptedIndex = (pIndex + kIndex) % RANGE;
            char encryptedChar = (char)(encryptedIndex + LOWER_RANGE);
            result += encryptedChar;
        }
        return result;
    }

    // Vigenere Decryption
    public static String vigenereDecryption(String encryptedText, String key) {
         //to be implemented by students
        if (!isStringInBounds(encryptedText) || !isStringInBounds(key))
            return "The selected string is not in bounds, Try again.";
        String result = "";
        for (int i = 0; i < encryptedText.length(); i++) {
            char e = encryptedText.charAt(i);
            char k = key.charAt(i % key.length());
            int eIndex = e - LOWER_RANGE;
            int kIndex = k - LOWER_RANGE;
            int decryptedIndex = (eIndex - kIndex + RANGE) % RANGE;
            char decryptedChar = (char)(decryptedIndex + LOWER_RANGE);
            result += decryptedChar;
        }
        return result;
    }


	/**
	 * Playfair Cipher encrypts two letters at a time instead of just one.
	 * It works as follows:
	 * A matrix (8X8 in our case) is built using a keyword
	 * Plaintext is split into letter pairs (e.g., ME ET YO UR).
	 * Encryption rules depend on the positions of the letters in the matrix:
	 *     Same row: replace each letter with the one to its right.
	 *     Same column: replace each with the one below.
	 *     Rectangle: replace each letter with the one in its own row but in the column of the other letter in the pair.
	 */

    public static String playfairEncryption(String plainText, String key) {
        String combined = key + ALPHABET64;
        String result = "";
        for (int i = 0; i < combined.length(); i++) {
            char c = combined.charAt(i);

            if (result.indexOf(c) == -1) {
                result += c;
            }
        }
        while (result.length() < 64) {
            result += "X";
        }

        char[][] matrix = new char[8][8];
        int k = 0;
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                matrix[i][j] = result.charAt(k);
                k++;
            }
        }
        String text = plainText;
        if (text.length() % 2 != 0) {
            text += "X";
        }
        String encrypted = "";

        for (int i = 0; i < text.length(); i += 2) {
            char a = text.charAt(i);
            char b = text.charAt(i + 1);
            int r1 = 0, c1 = 0, r2 = 0, c2 = 0;

            for (int r = 0; r < 8; r++) {
                for (int c = 0; c < 8; c++) {
                    if (matrix[r][c] == a) {
                        r1 = r;
                        c1 = c;
                    }

                    if (matrix[r][c] == b) {
                        r2 = r;
                        c2 = c;
                    }
                }
            }

            if (r1 == r2) {
                encrypted += matrix[r1][(c1 + 1) % 8];
                encrypted += matrix[r2][(c2 + 1) % 8];
            }
            else if (c1 == c2) {
                encrypted += matrix[(r1 + 1) % 8][c1];
                encrypted += matrix[(r2 + 1) % 8][c2];
            }
            else {
                encrypted += matrix[r1][c2];
                encrypted += matrix[r2][c1];
            }
        }

        return encrypted;
    }

    // Vigenere Decryption
    public static String playfairDecryption(String encryptedText, String key) {

        String combined = key + ALPHABET64;
        String result = "";
        // remove duplicates
        for (int i = 0; i < combined.length(); i++) {
            char c = combined.charAt(i);
            if (result.indexOf(c) == -1) {
                result += c;
            }
        }

        // make sure matrix string has 64 characters
        while (result.length() < 64) {
            result += ALPHABET64.charAt(result.length());
        }

        char[][] matrix = new char[8][8];
        int k = 0;
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                matrix[i][j] = result.charAt(k);
                k++;
            }
        }

        String decrypted = "";
        for (int i = 0; i < encryptedText.length(); i += 2) {

            char a = encryptedText.charAt(i);
            char b = encryptedText.charAt(i + 1);

            int r1 = 0, c1 = 0, r2 = 0, c2 = 0;

            for (int r = 0; r < 8; r++) {
                for (int c = 0; c < 8; c++) {
                    if (matrix[r][c] == a) {
                        r1 = r;
                        c1 = c;
                    }
                    if (matrix[r][c] == b) {
                        r2 = r;
                        c2 = c;
                    }
                }
            }

            // same row
            if (r1 == r2) {
                decrypted += matrix[r1][(c1 + 7) % 8];
                decrypted += matrix[r2][(c2 + 7) % 8];
            }
            // same column
            else if (c1 == c2) {
                decrypted += matrix[(r1 + 7) % 8][c1];
                decrypted += matrix[(r2 + 7) % 8][c2];
            }
            // rectangle rule
            else {
                decrypted += matrix[r1][c2];
                decrypted += matrix[r2][c1];
            }
        }
        return decrypted;
    }

    /**
     * Caesar Cipher is a simple substitution cipher that replaces each letter in a message 
     * with a letter some fixed number of positions down the alphabet. 
     * For example, with a shift of 3, 'A' would become 'D', 'B' would become 'E', and so on.
     */    
 
    public static String caesarEncryption(String plainText, int key) {
	//to be implemented by students
        if (!isStringInBounds(plainText))
            return "The selected string is not in bounds, Try again.";
        String result = "";
        for (int i = 0; i < plainText.length(); i++) {
            char c = plainText.charAt(i);
            int index = c - LOWER_RANGE;
            int encryptedIndex = (index + key) % RANGE;
            char encryptedChar = (char)(encryptedIndex + LOWER_RANGE);
            result += encryptedChar;
        }
        return result;
    }

    // Caesar Decryption
    public static String caesarDecryption(String encryptedText, int key) {
	//to be implemented by students
        if (!isStringInBounds(encryptedText))
            return "The selected string is not in bounds, Try again.";
        String result = "";
        for (int i = 0; i < encryptedText.length(); i++) {
            char c = encryptedText.charAt(i);
            int index = c - LOWER_RANGE;
            int decryptedIndex = (index - key + RANGE) % RANGE;
            char decryptedChar = (char)(decryptedIndex + LOWER_RANGE);
            result += decryptedChar;
        }
        return result;
    }    

}
