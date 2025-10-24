import java.time.*;

class Airplane {
    private String flightNumber, destination;
    private LocalDateTime departureTime;
    private boolean delayed = false;

    public Airplane(String flightNumber, String destination, LocalDateTime departureTime) {
        this.flightNumber = flightNumber; this.destination = destination; this.departureTime = departureTime;
    }

    public void delay(int minutes) {
        departureTime = departureTime.plusMinutes(minutes);
        delayed = true;
    }

    public String status() {
        return delayed ? "Delayed. New departure: " + departureTime : "On time";
    }
}

public class AirplaneExample {
    public static void main(String[] args) {
        Airplane plane = new Airplane("XY123", "Paris", LocalDateTime.of(2025, 10, 23, 12, 30));
        System.out.println(plane.status());
        plane.delay(45);
        System.out.println(plane.status());
    }
}