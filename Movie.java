import java.util.*;

class Movie {
    private String title, director;
    private List<String> actors = new ArrayList<>();
    private List<String> reviews = new ArrayList<>();

    public Movie(String title, String director) {
        this.title = title; this.director = director;
    }
    public void addActor(String actor) { actors.add(actor); }
    public void addReview(String review) { reviews.add(review); }
    public List<String> getReviews() { return reviews; }
}

public class MovieExample {
    public static void main(String[] args) {
        Movie m = new Movie("Inception", "Nolan");
        m.addActor("DiCaprio");
        m.addReview("Great!");
        System.out.println(m.getReviews());
    }
}