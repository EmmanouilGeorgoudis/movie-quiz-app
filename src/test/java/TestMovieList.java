import java.util.Arrays;
import java.util.List;

public class TestMovieList {

    public List<Movie> getTestMovies() {
        return testMovies;
    }

    List<Movie> testMovies = Arrays.asList(
            new Movie(
                    "1",
                    "The Dark Horizon",
                    2010,
                    Arrays.asList("Action", "Sci-Fi"),
                    null,
                    Arrays.asList("Scarlett Johansson", "Tom Hardy", "Michael Fassbender", "Emily Blunt"),
                    7.3,
                    Arrays.asList("English"),
                    132
            ),
            new Movie(
                    "2",
                    "Eternal Empire",
                    2012,
                    Arrays.asList("Adventure", "Drama", "Action"),
                    null,
                    Arrays.asList("Scarlett Johansson", "Leonardo DiCaprio", "Idris Elba", "Saoirse Ronan"),
                    8.3,
                    Arrays.asList("English", "French", "Spanish"),
                    144
            ),
            new Movie(
                    "3",
                    "Eternal Empire",
                    2015,
                    Arrays.asList("Drama"),
                    null,
                    Arrays.asList("Ryan Gosling", "Emma Stone", "Scarlett Johansson"),
                    7.4,
                    Arrays.asList("German"),
                    100
            )
    );
}