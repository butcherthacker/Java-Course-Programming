package cp213;

import java.time.LocalDate;

/**
 * Student class definition.
 *
 * @author Angus Thacker (thac1398@mylaurier.ca)
 * @version 2024-10-02
 */
public class Student implements Comparable<Student> {

    // Attributes
    private LocalDate birthDate = null;
    private String forename = "";
    private int id = 0;
    private String surname = "";

    /**
     * Instantiates a Student object.
     *
     * @param id        student ID number
     * @param surname   student surname
     * @param forename  name of forename
     * @param birthDate birthDate in 'YYYY-MM-DD' format
     */
    public Student(int id, String surname, String forename, LocalDate birthDate) {

	this.id = id;
	this.surname = surname;
	this.forename = forename;
	this.birthDate = birthDate;

	return;
    }

    /*
     * (non-Javadoc)
     *
     * @see java.lang.Object#toString() Creates a formatted string of student data.
     */
    @Override
    public String toString() {
	String string = "";

	String name;
	String student_id;
	String birth_date;
	name = "Name:" + "      " + this.surname + ", " + this.forename;
	student_id = "ID:" + "        " + this.id;
	birth_date = "Birthdate:" + " " + this.birthDate;

	string = name + "\n" + student_id + "\n" + birth_date + "\n";

	return string;
    }

    /*
     * (non-Javadoc)
     *
     * @see java.lang.Comparable#compareTo(java.lang.Object)
     */
    @Override
    public int compareTo(final Student target) {
	int result = 0;

	if (this.surname.equals(target.surname)) { // last names are the same
	    if (this.forename.equals(target.forename)) { // forenames are the same
		if (this.id < target.id) { // this id is lower number
		    result = -1;
		} else if (this.id > target.id) { // this id is higher number
		    result = 1;
		}

	    } else { // forenames are not the same
		if (this.forename.compareTo(target.forename) < 0) {
		    result = -1;
		} else {
		    result = 1;
		}
	    }
	} else {
	    if (this.surname.compareTo(target.surname) < 0) {
		result = -1;
	    } else {
		result = 1;
	    }
	}

	return result;
    }

    /**
     * Sets the students ID number
     * 
     * @param id - The students ID number
     */
    public void setId(int id) {
	this.id = id;
    }

    /**
     * Sets the students surname
     * 
     * @param surname The Students surname
     */
    public void setSurname(String surname) {
	this.surname = surname;
    }

    /**
     * Sets the students forename
     * 
     * @param forename The students forename
     */
    public void setForename(String forename) {
	this.forename = forename;
    }

    /**
     * Sets the students birth date
     * 
     * @param birthDate The students birth day in 'YYYY-MM-DD' format
     */
    public void setBirthDate(LocalDate birthDate) {
	this.birthDate = birthDate;
    }

    /**
     * Gets the students ID number
     * 
     * @return The students ID number
     */
    public int getId() {
	return this.id;
    }

    /**
     * Gets the students firstname
     * 
     * @return The students surname
     */
    public String getSurname() {
	return this.surname;
    }

    /**
     * Gets the students forename
     * 
     * @return The students forename
     */
    public String getForename() {
	return this.forename;
    }

    /**
     * Gets the students birthday
     * 
     * @return The students birthday in 'YYYY-MM-DD' format
     */
    public LocalDate getBirthDate() {
	return this.birthDate;
    }

}
