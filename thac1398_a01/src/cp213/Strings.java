package cp213;

/**
 * @author Angus Thacker (thac1398@mylaurier.ca)
 * @version 2024-10-02
 */
public class Strings {
    // Constants
    public static final String VOWELS = "aeiouAEIOU";

    /**
     * Determines if string is a "palindrome": a word, verse, or sentence (such as
     * "Able was I ere I saw Elba") that reads the same backward or forward. Ignores
     * case, spaces, digits, and punctuation in the string parameter s.
     *
     * @param string a string
     * @return true if string is a palindrome, false otherwise
     */
    public static boolean isPalindrome(final String string) {

	String stringlower = string.toLowerCase().replaceAll("[^a-z]", "");
	boolean palindrome = true;
	int i = 0;
	int n = (stringlower.length() - 1);

	while ((palindrome = true) && (i != n)) {

	    if ((stringlower.charAt(i) != (stringlower.charAt(n)))) {
		palindrome = false;
		break;
	    }

	    i++;
	    n--;
	}

	return palindrome;
    }

    /**
     * Determines if name is a valid Java variable name. Variables names must start
     * with a letter or an underscore, but cannot be an underscore alone. The rest
     * of the variable name may consist of letters, numbers and underscores.
     *
     * @param name a string to test as a Java variable name
     * @return true if name is a valid Java variable name, false otherwise
     */
    public static boolean isValid(final String name) {
	boolean is_valid = true;

	int i = 0;

	if (!((name.charAt(0) == '_') || (Character.isLetter(name.charAt(0))))) {
	    is_valid = false;
	}
	if ((name.charAt(0) == '_') && (name.length() == 1)) {
	    is_valid = false;
	}

	while ((is_valid == true) && (i < name.length())) {
	    if (!((name.charAt(i) == '_') || (Character.isLetterOrDigit(name.charAt(i))))) {
		is_valid = false;
	    }

	    i++;
	}

	return is_valid;
    }

    /**
     * Converts a word to Pig Latin. The conversion is:
     * <ul>
     * <li>if a word begins with a vowel, add "way" to the end of the word.</li>
     * <li>if the word begins with consonants, move the leading consonants to the
     * end of the word and add "ay" to the end of that. "y" is treated as a
     * consonant if it is the first character in the word, and as a vowel for
     * anywhere else in the word.</li>
     * </ul>
     * Preserve the case of the word - i.e. if the first character of word is
     * upper-case, then the new first character should also be upper case.
     *
     * @param word The string to convert to Pig Latin
     * @return the Pig Latin version of word
     */
    public static String pigLatin(String word) {
	String piglatin = word;

	boolean is_word = true;
	if (word == null) {
	    is_word = false;
	}

	int len = word.length();
	for (int i = 0; i < len; i++) {
	    if ((Character.isLetter(word.charAt(i)) == false)) {
		is_word = false;
	    }

	    if (is_word == true) {

		String firstLetter = word.substring(0, 1);

		if (VOWELS.contains(firstLetter)) {
		    piglatin = (word + "way");
		}

		else {
		    int firstVowelIndex = -1;
		    for (int j = 1; j < word.length(); j++) {
			char currentChar = word.charAt(j);
			if (VOWELS.contains(String.valueOf(currentChar)) || currentChar == 'y' || currentChar == 'Y') {
			    firstVowelIndex = j;
			    break;
			}
		    }

		    String prefix = word.substring(0, firstVowelIndex);
		    String restOfWord = word.substring(firstVowelIndex);

		    if (Character.isUpperCase(word.charAt(0))) {
			restOfWord = restOfWord.substring(0, 1).toUpperCase() + restOfWord.substring(1);
			prefix = prefix.toLowerCase();
		    }

		    piglatin = (restOfWord + prefix + "ay");
		}
	    }

	}
	return piglatin;
    }

}