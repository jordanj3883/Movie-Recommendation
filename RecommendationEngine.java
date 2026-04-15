
import java.util.*;

public class RecommendationEngine {

    // 🔹 Step 1: Compare two movies
    public static double computeMovieSimilarity(Movie m1, Movie m2) {

        double score = 0.0;

        // Genre match
        if (m1.getGenre().equalsIgnoreCase(m2.getGenre())) {
            score += 1.0;
        }

        // Keyword overlap
        int common = 0;
        for (String k : m1.getKeywords()) {
            if (m2.getKeywords().contains(k)) {
                common++;
            }
        }
        score += common * 0.5;

        // Title similarity (basic)
        if (m1.getTitle().toLowerCase().contains(m2.getTitle().toLowerCase()) ||
            m2.getTitle().toLowerCase().contains(m1.getTitle().toLowerCase())) {
            score += 0.3;
        }

        return score;
    }

    // Step 2: Generate recommendations
    public static List<Movie> recommendMovies(
            User user,
            List<Movie> allMovies,
            Map<String, Movie> movieMap) {

        Map<String, Double> scores = new HashMap<>();

        // Loop through movies user liked
        for (String watchedId : user.getRatings().keySet()) {

            Movie watched = movieMap.get(watchedId);

            for (Movie candidate : allMovies) {

                // Skip already watched
                if (!user.getRatings().containsKey(candidate.getId())) {

                    double similarity =
                            computeMovieSimilarity(watched, candidate);

                    scores.put(candidate.getId(),
                            scores.getOrDefault(candidate.getId(), 0.0) + similarity);
                }
            }
        }

        // Sort by score
        List<Map.Entry<String, Double>> sorted =
                new ArrayList<>(scores.entrySet());

        sorted.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));

        // Return top 5
        List<Movie> recommendations = new ArrayList<>();

        for (int i = 0; i < Math.min(5, sorted.size()); i++) {
            recommendations.add(movieMap.get(sorted.get(i).getKey()));
        }

        return recommendations;
    }
}