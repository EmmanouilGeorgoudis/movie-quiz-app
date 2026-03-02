import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SearchMethodsTest {

    public SearchMethods sm = new SearchMethods();
    List<Movie> testMovies;

    public SearchMethodsTest() {
        testMovies = new TestMovieList().getTestMovies();
    }

    @Test
    void howManyMovies() {
        long actual = sm.howManyMovies(testMovies);
        long expected = 3;
        assertEquals(expected, actual);
    }

    @Test
    void lengthOfLongestMovie() {
        long actual = sm.lengthOfLongestMovie(testMovies);
        long expected = 144;
        assertEquals(expected, actual);
    }

    @Test
    void howManyUniqueGenres() {
        long actual = sm.howManyUniqueGenres(testMovies);
        long expected = 4;
        assertEquals(expected, actual);
    }

    @Test
    void actorsInHighestRatedMovie() {
        List<String> actual = sm.actorsInHighestRatedMovie(testMovies);
        List<String> expected = Arrays.asList("Scarlett Johansson", "Leonardo DiCaprio", "Idris Elba", "Saoirse Ronan");
        assertEquals(expected, actual);
    }

    @Test
    void movieWithTheFewestActorsListed() {
        String actual = sm.movieWithTheFewestActorsListed(testMovies);
        String expected = "Eternal Empire";
        assertEquals(expected, actual);
    }

    @Test
    void amountOfActorsInMoreThanOneMovie() {
        long actual = sm.amountOfActorsInMoreThanOneMovie(testMovies);
        long expected = 1;
        assertEquals(expected, actual);
    }

    @Test
    void actorInTheMostMovies() {
        String actual = sm.actorInTheMostMovies(testMovies);
        String expected = "Scarlett Johansson";
        assertEquals(expected, actual);
    }

    @Test
    void allUniqueLanguages() {
        long actual = sm.allUniqueLanguages(testMovies);
        long expected = 4;
        assertEquals(expected, actual);
    }

    @Test
    void anyDoubletteTitles() {
        boolean actual = sm.anyDoubletteTitles(testMovies);
        boolean expected = true;
        assertEquals(expected, actual);
    }
}