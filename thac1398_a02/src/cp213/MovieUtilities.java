package cp213;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Utilities for working with Movie objects.
 *
 * @author Angus Thacker (thac1398@mylaurier.ca)
 * @version 2024-10-09
 */
public class MovieUtilities {

    /**
     * Counts the number of movies in each genre given in Movie.GENRES. An empty
     * movies list should produce a count array of: [0,0,0,0,0,0,0,0,0,0,0]
     *
     * @param movies List of movies.
     * @return Number of genres across all Movies. One entry for each genre in the
     *         Movie.GENRES array.
     */
    public static int[] genreCounts(final ArrayList<Movie> movies) {

	int[] values = new int[11];
	for (int i = 0; i < 11; i++) {
	    for (Movie m : movies) {
		if (m.getGenre() == i) {
		    values[i] += 1;
		}
	    }
	}

	return values;
    }

    /**
     * Creates a Movie object by requesting data from a user. Uses the format:
     *
     * <pre>
    Title:
    Year:
    Director:
    Rating:
    Genres:
    0: science fiction
    1: fantasy
    ...
    10: mystery
    
    Enter a genre number:
     * </pre>
     *
     * @param keyboard A keyboard (System.in) Scanner.
     * @return A Movie object.
     */
    public static Movie getMovie(final Scanner keyboard) {

	System.out.print("Title: ");
	String title = keyboard.nextLine();

	System.out.print("Year: ");
	int year = Integer.parseInt(keyboard.nextLine());

	System.out.print("Director: ");
	String director = keyboard.nextLine();

	System.out.print("Rating: ");
	Double rating = Double.parseDouble(keyboard.nextLine());

	System.out.print("Genres: ");
	String genresList = Movie.genresMenu();

	System.out.print(genresList);
	System.out.print("\nEnter a genre number: ");

	int genre = Integer.parseInt(keyboard.nextLine());

	Movie newMovie = new Movie(title, year, director, rating, genre);

	return newMovie;
    }

    /**
     * Creates a list of Movies whose genre is equal to the genre parameter.
     *
     * @param movies List of movies.
     * @param genre  Genre to compare against.
     * @return List of movies of genre.
     */
    public static ArrayList<Movie> getByGenre(final ArrayList<Movie> movies, final int genre) {

	ArrayList<Movie> list = new ArrayList<>();

	for (Movie m : movies) {
	    if (m.getGenre() == genre) {
		list.add(m);
	    }
	}
	return list;
    }

    /**
     * Creates a list of Movies whose ratings are equal to or higher than rating.
     *
     * @param movies List of movies.
     * @param rating Rating to compare against.
     * @return List of movies of rating or higher.
     */
    public static ArrayList<Movie> getByRating(final ArrayList<Movie> movies, final double rating) {

	ArrayList<Movie> list = new ArrayList<>();

	for (Movie m : movies) {
	    if (m.getRating() >= rating) {
		list.add(m);
	    }
	}
	return list;
    }

    /**
     * Creates a list of Movies from a particular year.
     *
     * @param movies List of movies.
     * @param year   Year to compare against.
     * @return List of movies of year.
     */
    public static ArrayList<Movie> getByYear(final ArrayList<Movie> movies, final int year) {

	ArrayList<Movie> list = new ArrayList<>();

	for (Movie m : movies) {
	    if (m.getYear() == year) {
		list.add(m);
	    }
	}
	return list;
    }

    /**
     * Asks a user to select a genre from a list of genres displayed by calling
     * Movie.genresMenu() and returns an integer genre code. The genre must be a
     * valid index to an item in Movie.GENRES.
     *
     * @param keyboard A keyboard (System.in) Scanner.
     * @return An integer genre code.
     */
    public static int readGenre(final Scanner keyboard) {

	System.out.println(Movie.genresMenu());
	System.out.println("Enter a genre number: ");

	int number = keyboard.nextInt();
	return number;
    }

    /**
     * Creates and returns a Movie object from a line of formatted string data.
     *
     * @param line A vertical bar-delimited line of movie data in the format
     *             title|year|director|rating|genre
     * @return The data from line as a Movie object.
     */
    public static Movie readMovie(final String line) {

	String[] movieData = line.split("\\|");
	String title = movieData[0];
	int year = Integer.valueOf(movieData[1]);
	String director = movieData[2];
	double rating = Double.valueOf(movieData[3]);
	int genre = Integer.valueOf(movieData[4]);
	Movie newMovie = new Movie(title, year, director, rating, genre);

	return newMovie;
    }

    /**
     * Reads a list of Movies from a file.
     *
     * @param fileIn A Scanner of a Movie data file in the format
     *               title|year|director|rating|genre
     * @return A list of Movie objects.
     */
    public static ArrayList<Movie> readMovies(final Scanner fileIn) {

	Movie movieObject;
	ArrayList<Movie> movieList = new ArrayList<Movie>();
	while (fileIn.hasNext()) {
	    String line = fileIn.nextLine();
	    line.trim();
	    movieObject = MovieUtilities.readMovie(line);
	    movieList.add(movieObject);
	}

	return movieList;
    }

    /**
     * Writes the contents of a list of Movie to a PrintStream.
     *
     * @param movies A list of Movie objects.
     * @param ps     Output PrintStream.
     */
    public static void writeMovies(final ArrayList<Movie> movies, PrintStream ps) {

	for (Movie m : movies) {
	    m.write(ps);
	}

	return;
    }

}
