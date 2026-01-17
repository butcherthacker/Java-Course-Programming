package cp213;

import java.io.PrintStream;
import java.util.Scanner;

/**
 * @author Angus Thacker (thac1398@mylaurier.ca)
 * @version 2024-10-02
 */
public class SerialNumber {

    /**
     * Determines if a string contains all digits.
     *
     * @param str The string to test.
     * @return true if str is all digits, false otherwise.
     */
    public static boolean allDigits(final String str) {

	boolean digits = true;
	int length = str.length();

	String stringcheck = str.replaceAll("[^0-9]", "");

	int lengthcheck = stringcheck.length();

	if (lengthcheck != length) {
	    digits = false;
	}

	return digits;
    }

    /**
     * Determines if a string is a good serial number. Good serial numbers are of
     * the form 'SN/nnnn-nnn', where 'n' is a digit.
     *
     * @param sn The serial number to test.
     * @return true if the serial number is valid in form, false otherwise.
     */
    public static boolean validSn(final String sn) {

	boolean valid = true;
	String sncheck = "";

	if (!((sn.charAt(0) == 'S') && (sn.charAt(1) == 'N') && (sn.charAt(2) == '/') && (sn.charAt(7) == '-')
		&& (sn.length() == 11))) {
	    valid = false;
	}

	if (valid == true) {
	    sncheck = sn.replaceAll("[^0-9]", "");
	    int length = sncheck.length();
	    if (length != 7) {
		valid = false;
	    }

	}

	return valid;
    }

    /**
     * Evaluates serial numbers from a file. Writes valid serial numbers to
     * good_sns, and invalid serial numbers to bad_sns. Each line of fileIn contains
     * a (possibly valid) serial number.
     *
     * @param fileIn  a file already open for reading
     * @param goodSns a file already open for writing
     * @param badSns  a file already open for writing
     */
    public static void validSnFile(final Scanner fileIn, final PrintStream goodSns, final PrintStream badSns) {

	String s;

	while (fileIn.hasNextLine()) {
	    s = fileIn.nextLine();
	    if (validSn(s)) {
		goodSns.println(s);
	    } else {
		badSns.println(s);
	    }
	}

	return;
    }

}
