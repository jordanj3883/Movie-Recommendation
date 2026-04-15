
import java.util.*;

public class Main {

    public static void main(String[] args) {


        // Create movies
        Movie m1 = new Movie("M1", "Inception", "Sci-Fi",
                Arrays.asList("dream", "mind", "thriller"));

        Movie m2 = new Movie("M2", "Interstellar", "Sci-Fi",
                Arrays.asList("space", "time", "future"));

        Movie m3 = new Movie("M3", "Titanic", "Romance",
                Arrays.asList("love", "ship", "tragedy"));
        List<Movie> movies = Arrays.asList(m1, m2, m3);

        // Map for quick lookup
        Map<String, Movie> movieMap = new HashMap<>();
        for (Movie m : movies) {
            movieMap.put(m.getId(), m);
        }

        // Create user
        User user = new User("U1");
        user.rateMovie("M1", 5); // User likes Inception

        // Get recommendations
        List<Movie> recs = RecommendationEngine.recommendMovies(
                user, movies, movieMap);

        // Print results
        System.out.println("Recommended Movies:");
        for (Movie m : recs) {
            System.out.println(m.getTitle());
        }
    }
}