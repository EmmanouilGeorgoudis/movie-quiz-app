import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;


public class MongoDBAtlasDownload {

    private List<Movie> movieList;

    SearchMethods sm = new SearchMethods();

    public MongoDBAtlasDownload(int yearToSearch) {

        String uri = System.getenv("MONGO_URI");

        try (MongoClient mongoClient = MongoClients.create(uri)) {
            MongoDatabase database = mongoClient.getDatabase("sample_mflix");
            MongoCollection<Document> moviesCollection = database.getCollection("movies");

            movieList = new ArrayList<>();
            for (Document doc : moviesCollection.find(new Document("year", yearToSearch))) {
                    movieList.add(Movie.fromDocument(doc));
            }

            System.out.println("Amount of movies: " + sm.howManyMovies(movieList));
            System.out.println("Length of longest movie: " + sm.lengthOfLongestMovie(movieList));
            System.out.println("Amount of unique genres: " + sm.howManyUniqueGenres(movieList));
            System.out.println("Actors in highest rated movie: " + sm.actorsInHighestRatedMovie(movieList));
            System.out.println("Movie with fewest actors: " + sm.movieWithTheFewestActorsListed(movieList));
            System.out.println("Amount of actors in more than one movie: " + sm.amountOfActorsInMoreThanOneMovie(movieList)); //Får exceptions om jag ändrar söknings år
            System.out.println("Actor in the most movies: " + sm.actorInTheMostMovies(movieList));
            System.out.println("Amount of unique languages: " + sm.allUniqueLanguages(movieList));
            System.out.println("Has doublette titles: " + sm.anyDoubletteTitles(movieList));

        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    public List<Movie> getMovies() {
        return movieList;
    }
}