import java.util.*;

class Reservation {
    private String id, type;
    public Reservation(String id, String type) { this.id = id; this.type = type; }
    public String getId() { return id; }
    public String getType() { return type; }
}

class TravelService {
    private List<Reservation> reservations = new ArrayList<>();

    public List<String> searchFlights(String from, String to) {
        return Arrays.asList("Flight1", "Flight2");
    }
    public List<String> searchHotels(String location) {
        return Arrays.asList("HotelA", "HotelB");
    }
    public void bookReservation(Reservation res) { reservations.add(res); }
    public void cancelReservation(String id) {
        reservations.removeIf(r -> r.getId().equals(id));
    }
}

public class TravelSearchExample {
    public static void main(String[] args) {
        TravelService ts = new TravelService();
        System.out.println(ts.searchFlights("NYC", "LON"));
        System.out.println(ts.searchHotels("Paris"));
        ts.bookReservation(new Reservation("R1", "Flight"));
        ts.cancelReservation("R1");
    }
}