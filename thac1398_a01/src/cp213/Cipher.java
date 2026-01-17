package cp213;

/**
 * @author Angus Thacker (thac1398@mylaurier.ca)
 * @version 2024-10-02
 */
public class Cipher {
    // Constants
    public static final String ALPHA = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final int ALPHA_LENGTH = ALPHA.length();

    /**
     * Encipher a string using a shift cipher. Each letter is replaced by a letter
     * 'n' letters to the right of the original. Thus for example, all shift values
     * evenly divisible by 26 (the length of the English alphabet) replace a letter
     * with itself. Non-letters are left unchanged.
     *
     * @param s string to encipher
     * @param n the number of letters to shift
     * @return the enciphered string in all upper-case
     */
    public static String shift(final String s, final int n) {

	String cipher = "";
	for (int i = 0; i < s.length(); i++) {
	    char currChar = s.charAt(i);
	    char currCharUpper = Character.toUpperCase(currChar);
	    int currCharIndex = ALPHA.indexOf(currCharUpper);

	    if (Character.isLetter(currCharUpper)) {
		int newCharIdx = (currCharIndex + n) % ALPHA_LENGTH;
		cipher += ALPHA.charAt(newCharIdx);
	    } else {
		cipher += currChar;
	    }
	}

	return cipher;
    }

    /**
     * Encipher a string using the letter positions in ciphertext. Each letter is
     * replaced by the letter in the same ordinal position in the ciphertext.
     * Non-letters are left unchanged. Ex:
     *
     * <pre>
    Alphabet:   ABCDEFGHIJKLMNOPQRSTUVWXYZ
    Ciphertext: AVIBROWNZCEFGHJKLMPQSTUXYD
     * </pre>
     *
     * A is replaced by A, B by V, C by I, D by B, E by R, and so on. Non-letters
     * are ignored.
     *
     * @param s          string to encipher
     * @param ciphertext ciphertext alphabet
     * @return the enciphered string in all upper-case
     */
    public static String substitute(final String s, final String ciphertext) {
	String cipher = "";
	for (int i = 0; i < s.length(); i++) {
	    char currChar = s.charAt(i);
	    int currCharIndex = ALPHA.indexOf(currChar);

	    if (currCharIndex != -1) {
		cipher += Character.toUpperCase(ciphertext.charAt(currCharIndex));
	    } else {
		cipher += currChar;
	    }
	}

	return cipher;
    }

}
