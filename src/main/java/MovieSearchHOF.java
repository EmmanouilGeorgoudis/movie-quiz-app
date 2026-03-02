import java.util.List;
import java.util.Scanner;

public class MovieSearchHOF {

    final SearchMethods sm = new SearchMethods();
    List<Movie> movies;

    final Scanner sc = new Scanner(System.in);

    MovieAnalyzer<List<String>> highestRatedFilmActors = sm::actorsInHighestRatedMovie;
    MovieAnalyzer<String> mostFrequentActor = sm::actorInTheMostMovies;
    MovieAnalyzer<Boolean> isIncluded = sm::isIncludedActor;

    //Högre ordningens funktion!
    public <R> R actorSearcher(MovieAnalyzer<R> as) {
        return as.analyze(movies);
    }


    MovieAnalyzer<Long> moviesAmount = sm::howManyMovies;
    MovieAnalyzer<Long> longestMovie = sm::lengthOfLongestMovie;
    MovieAnalyzer<Long> uniqueGenres = sm::howManyUniqueGenres;
    //Andra högre ordningens funktion
    public <R> R movieSearcher(MovieAnalyzer<R> as) {
        return as.analyze(movies);
    }

    public void HOFDemo() {

        while(true) {

            System.out.println("Which year do you want to search?");
            int userYear = Integer.parseInt(sc.nextLine());
            MongoDBAtlasDownload download = new MongoDBAtlasDownload(userYear);

            movies = download.getMovies();

            System.out.println("Question 1:");
            System.out.println("Which actor appeared in the most movies in " + userYear + "?");
            String answer = sc.nextLine();

            String mostFrActor = actorSearcher(mostFrequentActor);

            if(answer.equalsIgnoreCase(mostFrActor)) {
                System.out.println("Correct answer!");
            } else {
                System.out.println("Wrong! The correct answer is: " + mostFrActor + ".");
            }

            System.out.println("\n\nQuestion 2:");
            System.out.println("Did " + mostFrActor + " appear in the highest-rated movie of " + userYear + "? (yes/no)");
            boolean yesAnswer = sc.nextLine().equalsIgnoreCase("yes");

            if ((actorSearcher(isIncluded) && yesAnswer) || (!actorSearcher(isIncluded) && !yesAnswer)) {
                System.out.println("Right answer!");
            } else {
                System.out.println("Wrong answer :(");
            }

            System.out.println("\nThe cast of the highest-rated movie is:");
            List<String> actors = actorSearcher(highestRatedFilmActors);
            System.out.println(actors);


            //Nedan kommer andra hof
            System.out.println("\nQuestion 3:");
            long totalMovies = movieSearcher(moviesAmount);
            System.out.println("How many movies were released in " + userYear + "?");
            long userMoviesReleased = Long.parseLong(sc.nextLine());

            if(userMoviesReleased == totalMovies) {
                System.out.println("Correct!");
            } else {
                System.out.println("Wrong! The correct answer is: " + totalMovies);
            }

            System.out.println("\nQuestion 4:");
            long longest = movieSearcher(longestMovie);
            System.out.println("What is the length (in minutes) of the longest movie of " + userYear + "?");
            long userLongestMovie = Long.parseLong(sc.nextLine());

            if(userLongestMovie == longest) {
                System.out.println("Correct!");
            } else {
                System.out.println("Wrong! The correct answer is: " + longest);
            }

            System.out.println("\nQuestion 5:");
            long uniqueG = movieSearcher(uniqueGenres);
            System.out.println("How many unique genres were there in " + userYear + "?");
            long userGenres = Long.parseLong(sc.nextLine());

            if(userGenres == uniqueG) {
                System.out.println("Correct!");
            } else {
                System.out.println("Wrong! The correct answer is: " + uniqueG);
            }

            System.out.println("\nPress Enter to play again...");
            sc.nextLine();
        }
    }

    public static void main(String[] args) {
        MovieSearchHOF movieSearchHOF = new MovieSearchHOF();
        movieSearchHOF.HOFDemo();
    }
}