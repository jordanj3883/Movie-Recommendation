

import java.util.List;

public class Movie {

    private String id;
    private String title;
    private String genre;
    private List<String> keywords;
     public static void main(String[] args) {
        
    }
    public Movie(String id, String title, String genre, List<String> keywords) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.keywords = keywords;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public List<String> getKeywords() { return keywords; }
}