

import java.util.HashMap;
import java.util.Map;

public class User {
    public static void main(String[] args) {
        
    }
    private String id;
    private Map<String, Double> ratings;

    public User(String id) {
        this.id = id;
        this.ratings = new HashMap<>();
    }

    public void rateMovie(String movieId, double rating) {
        ratings.put(movieId, rating);
    }

    public Map<String, Double> getRatings() {
        return ratings;
    }

    public String getId() {
        return id;
    }
}