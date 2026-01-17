package cp213;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * Arrays Lab task methods.
 *
 * @author Angus Thacker (thac1398@mylaurier.ca)
 * @version 2024-10-10
 */
public class ArraysTest {

    /**
     * Tests arrays.
     *
     * @param args unused default parameter
     */
    public static void main(final String[] args) {
	System.out.println("Task 1");
	System.out.println(ArraysTest.task1());
	System.out.println("\nTask 2");
	System.out.println(ArraysTest.task2());
	System.out.println("\nTask 3");
	System.out.println(ArraysTest.task3());
	System.out.println("\nTask 4");
	System.out.println(ArraysTest.task4());
	System.out.println("\nTask 5");
	System.out.println(Arrays.toString(ArraysTest.task5()));
    }

    /**
     * Print the contents of the arrays first and second using a standard for loop.
     *
     * @return true if second contains the same values as first, false otherwise
     */
    public static boolean task1() {
	final int[] first = { 1, 3, 5, 7, 9 };
	final int[] second = first;

	// your code here

	System.out.println("Contents in first array: ");
	for (int i = 0; i < first.length; i++) {
	    System.out.print(first[i] + ",");
	}

	System.out.println("\nContents in second array: ");
	for (int i = 0; i < second.length; i++) {
	    System.out.print(second[i] + ",");
	}

	boolean comparison = true;
	int i = 0;

	while ((i < second.length) && (comparison == true)) {
	    if (second[i] != first[i]) {
		comparison = false;
	    } else {
		i++;
	    }
	}
	System.out.print("\n");
	return comparison;
    }

    /**
     * Double the contents of the array first with a standard for loop.
     *
     * @return true if second contains the same values as first, false otherwise
     */
    public static boolean task2() {
	final int[] first = { 1, 3, 5, 7, 9 };
	final int[] second = first;

	for (int i = 0; i < first.length; i++) {
	    first[i] = first[i] * 2;
	}

	System.out.println("Contents in first array: ");
	for (int i = 0; i < first.length; i++) {
	    System.out.print(first[i] + ",");
	}

	System.out.println("\nContents in second array: ");
	for (int i = 0; i < second.length; i++) {
	    System.out.print(second[i] + ",");
	}

	boolean comparison = true;
	int i = 0;

	while ((i < second.length) && (comparison == true)) {
	    if (second[i] != first[i]) {
		comparison = false;
	    } else {
		i++;
	    }
	}
	System.out.print("\n");
	return comparison;
    }

    /**
     * Double the contents of the array first with an enhanced for loop.
     *
     * @return true if the values in first are permanently changed, false otherwise
     */
    public static boolean task3() {
	final int[] first = { 1, 3, 5, 7, 9 };

	for (int value : first) {
	    value = value * 2;
	}

	System.out.println("Contents in first array: ");
	for (int value : first) {
	    System.out.print(value + ",");
	}

	boolean comparison = true;
	int i = 0;

	while ((i < first.length) && (comparison == true)) {
	    if (first[i] != first[i] * 2) {
		comparison = false;
	    } else {
		i++;
	    }
	}

	System.out.print("\n");
	return comparison;
    }

    /**
     * Attempt to assign the array first to a row of the 2D array third.
     *
     * @return true if this is allowed, false otherwise
     */
    public static boolean task4() {
	final int[] first = { 1, 3, 5, 7, 9 };
	final int[][] third = new int[1][];

	third[0] = first;
	boolean allowed = false;
	if (third[0] == first) {
	    allowed = true;
	}

	System.out.println("First array: ");
	for (int i = 0; i < first.length; i++) {
	    System.out.print(first[i] + ",");
	}

	System.out.print("\n");
	return allowed;
    }

    /**
     * Assign the values 0 through 9 to an Integer ArrayList.
     *
     * @return the contents of the ArrayList as an Integer[] array.
     */
    public static Integer[] task5() {
	final ArrayList<Integer> values = new ArrayList<>();

	for (int i = 0; i < 10; i++) {
	    values.add(i);
	}

	Integer[] array_list = new Integer[values.size()];
	array_list = values.toArray(array_list);

	return array_list;
    }
}
