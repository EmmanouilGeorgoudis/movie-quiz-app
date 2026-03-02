import java.util.Comparator;
import java.util.List;

public class SearchMethods {

    public long howManyMovies(List<Movie> movies) {
        return movies.size();

    }

    public long lengthOfLongestMovie(List<Movie> movies) {
        return movies
                .stream()
                .mapToInt(Movie::getRuntime)
                .summaryStatistics()
                .getMax();
    }

    public long howManyUniqueGenres(List<Movie> movies) {
        return movies
                .stream()
                .flatMap(m -> m.getGenres().stream())
                .distinct()
                .count();
    }

    public List<String> actorsInHighestRatedMovie(List<Movie> movies) {
        return movies
                .stream()
                .max((m1, m2) -> Double.compare(m1.getImdbRating(), m2.getImdbRating()))
                .map(Movie::getCast)
                .orElse(List.of());
    }

    //Bättre version, måste man returnera en List?
//    public String actorsInHighestRatedMovie(List<Movie> movies) {
//        return movies
//                .stream()
//                .filter(m -> m.getCast() != null)
//                .max((m1, m2) -> Double.compare(m1.getImdbRating(), m2.getImdbRating()))
//                .map(m -> m.getCast()
//                        .stream()
//                        .collect(Collectors.joining(", ")))
//                .orElse("Didn't find any actors");
//    }

    public String movieWithTheFewestActorsListed(List<Movie> movies) {
        return movies
                .stream()
                .min((m1, m2) -> Integer.compare(m1.getCast().size(), m2.getCast().size()))
                .map(Movie::getTitle)
                .orElse("Didn't find.");
    }

    //skiss över hur jag ska formulera funktionen (filter.(flatMap(m.getCast).count > 1).count) anymatch?
    //för varje skådespelare, om en medverkar i fler än en count(), filtrera med distinct en i taget?
    public long amountOfActorsInMoreThanOneMovie(List<Movie> movies) {
        return movies
                .stream()
                .flatMap(m -> m.getCast().stream())
                .distinct()
                .filter(actor -> movies.stream()
                        .filter(m -> m.getCast().contains(actor))
                        .count() > 1)
                .count();
    }

    //flatMap(m.getCast).distinct isolerar en skådespelare
    //filter(anyMatch.filter(m.getCast().contains(actor))).count()
    //någon sorts compareTo eller max eller summaryStatistics().getMax() ?

    public String actorInTheMostMovies(List<Movie> movies) {
        return movies
                .stream()
                .flatMap(m -> m.getCast().stream())
                .distinct()
                .max(Comparator
                        .comparingLong(actor -> movies.stream()
                                .filter(m -> m.getCast().contains(actor))
                                .count()))
                .orElse("Didn't find any actor");
    }


    public long allUniqueLanguages(List<Movie> movies) {
        return movies
                .stream()
                .flatMap(m -> m.getLanguages().stream())
                .distinct()
                .count();
    }

    public boolean anyDoubletteTitles(List<Movie> movies) {
        return movies
                .stream()
                .map(m -> m.getTitle())
                .distinct()
                .count() != movies.size();
    }

    //Extra metod till min HOF, den var verkligen inte värd att skrivas som pipeline
    public boolean isIncludedActor(List<Movie> movies) {
        String actorSearch = actorInTheMostMovies(movies);
        List<String> highestRatedCast = actorsInHighestRatedMovie(movies);
        return highestRatedCast.contains(actorSearch);
    }
}