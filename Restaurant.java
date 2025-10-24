import java.util.*;

class Restaurant {
    private Map<String, Double> menu = new HashMap<>();
    private List<Double> ratings = new ArrayList<>();

    public void addItem(String item, double price) { menu.put(item, price); }
    public void removeItem(String item) { menu.remove(item); }
    public void addRating(double rating) { ratings.add(rating); }
    public double averageRating() {
        return ratings.isEmpty() ? 0 : ratings.stream().mapToDouble(r -> r).average().getAsDouble();
    }
}

public class RestaurantExample {
    public static void main(String[] args) {
        Restaurant r = new Restaurant();
        r.addItem("Burger", 5.0);
        r.addItem("Pizza", 8.0);
        r.addRating(4.5);
        r.addRating(3.9);
        System.out.println("Average rating: " + r.averageRating());
        r.removeItem("Pizza");
    }
}
