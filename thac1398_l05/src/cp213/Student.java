package cp213;

/**
 * Inherited class in simple example of inheritance / polymorphism.
 *
 * @author Angus Thacker (thac1398@mylaurier.ca)
 * @version 2024-10-30
 */
public class Student extends Person {

    protected String id = null;

    /**
     * Student constructor
     *
     * @param lastName  Student last name (surname): defined in Person
     * @param firstName Student first name (given name): defined in Person
     * @param id        Student id number
     */
    public Student(final String lastName, final String firstName, final String id) {
	super(lastName, firstName);
	this.id = id;
    }

    /**
     * Getter for id.
     *
     * @return this.id
     */
    public String getId() {
	return this.id;
    }

    /**
     * Creates formatted string version of Student.
     */
    @Override
    public String toString() {
	return (super.toString() + ": " + this.id);
    }

}
