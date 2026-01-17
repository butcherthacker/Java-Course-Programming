package cp213;

import java.io.PrintStream;

/**
 * Movie class definition.
 *
 * @author Angus Thacker (thac1398@mylaurier.ca)
 * @version 2024-10-09
 */
public class Movie implements Comparable<Movie> {

    // Constants
    /**
     * The first year movies were produced.
     */
    public static final int FIRST_YEAR = 1888;
    /**
     * The names of movie genres.
     */
    public static final String[] GENRES = { "science fiction", "fantasy", "drama", "romance", "comedy", "zombie",
	    "action", "historical", "horror", "war", "mystery" };
    /**
     * The maximum allowed Movie rating.
     */
    public static final double MAX_RATING = 10.0;
    /**
     * The minimum allowed Movie rating.
     */
    public static final double MIN_RATING = 0.0;

    /**
     * Creates a string of movie genres in the format:
     *
     * <pre>
     0: science fiction
     1: fantasy
     2: drama
    ...
    10: mystery
     * </pre>
     *
     * @return A formatted numbered string of Movie genres.
     */
    public static String genresMenu() {

	String menu = "\n";
	int i = 0;
	String s;
	for (String genre : GENRES) {
	    s = Integer.toString(i);
	    if (s.length() == 1) {
		menu += " " + s + " " + genre + "\n";
	    } else {
		menu += s + " " + genre + "\n";
	    }
	    i += 1;
	}
	return menu;
    }

    // Attributes
    private String director = "";
    private int genre = -1;
    private double rating = 0;
    private String title = "";
    private int year = 0;

    /**
     * Instantiates a Movie object.
     *
     * @param title    Movie title.
     * @param year     Year of release.
     * @param director Name of director.
     * @param rating   Rating of 1 - 10 from IMDB.
     * @param genre    Number representing Movie genre.
     */
    public Movie(final String title, final int year, final String director, final double rating, final int genre) {

	this.director = director;
	this.genre = genre;
	this.setRating(rating);
	this.title = title;
	this.year = year;

	return;
    }

    /**
     * Movies are compared by title, then by year if the titles match. Must ignore
     * case. Ex: Zulu, 1964 precedes Zulu, 2013. Returns:
     * <ul>
     * <li>0 if this equals target</li>
     * <li>&lt; 0 if this precedes target</li>
     * <li>&gt; 0 if this follows target</li>
     * </ul>
     */
    /*
     * (non-Javadoc)
     *
     * @see java.lang.Comparable#compareTo(java.lang.Object)
     */
    @Override
    public int compareTo(final Movie target) {

	// this is first in alpha
	if (this.title.compareToIgnoreCase(target.title) < 0) {
	    return -1;
	}
	// this is lower in alpha
	else if (this.title.compareToIgnoreCase(target.title) > 0) {
	    return 1;
	}
	// equal strings
	else {
	    // this is first in ORIGIN
	    if (this.year < target.year) {
		return -1;

	    }
	    // this is later in ORIGIN
	    else if (this.year > target.year) {
		return 1;
	    }
	    // both foods are equal
	    else {
		return 0;
	    }
	}
    }

    /**
     * Converts a genre integer to a string.
     *
     * @return The string version of the genre number.
     */
    public String genreToName() {

	return GENRES[this.genre];
    }

    /**
     * Director getter.
     *
     * @return The director.
     */
    public String getDirector() {

	return this.director;
    }

    /**
     * Genre getter.
     *
     * @return The genre number.
     */
    public int getGenre() {

	// your code here

	return this.genre;
    }

    /**
     * Rating getter.
     *
     * @return The rating.
     */
    public double getRating() {

	// your code here

	return this.rating;
    }

    /**
     * Title getter.
     *
     * @return The title.
     */
    public String getTitle() {

	// your code here

	return this.title;
    }

    /**
     * Year getter.
     *
     * @return The year.
     */
    public int getYear() {

	// your code here

	return this.year;
    }

    /**
     * Creates a formatted string of Movie key data in the format "title, year". Ex:
     * "Zulu, 1964".
     *
     * @return A Movie key as a string.
     */
    public String key() {
	return String.format("%s, %d", this.title, this.year);
    }

    /**
     * Rating setter.
     *
     * @param rating The new rating.
     */
    public void setRating(final double rating) {

	this.rating = rating;

    }

    /**
     * Returns a string in the format:
     *
     * <pre>
    Title:    title
    Year:     year
    Director: director
    Rating:   rating
    Genre:    genre
     * </pre>
     *
     */
    /*
     * (non-Javadoc)
     *
     * @see java.lang.Object#toString() Creates a formatted string of movie data.
     */
    @Override
    public String toString() {

	String str = "Title:    " + this.title + "\n" + "Year:     " + this.year + "\n" + "Director: " + this.director
		+ "\n" + "Rating:   " + this.rating + "\n" + "Genre:    " + GENRES[this.genre] + "\n";

	return str;
    }

    /**
     * Writes a single line of movie data to an open PrintStream in the format:
     * title|year|director|rating|genre
     *
     * @param ps Output PrintStream.
     */
    public void write(final PrintStream ps) {

	ps.println(this.title + "|" + this.year + "|" + this.director + "|" + "|" + this.rating + "|" + "|" + this.genre
		+ "|");

	return;
    }

}
