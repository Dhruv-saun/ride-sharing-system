public class Ride {
    private String driver;
    private String destination;
    private int seats;
    private double fare;

    public Ride(String driver, String destination, int seats, double fare) {
        this.driver = driver;
        this.destination = destination;
        this.seats = seats;
        this.fare = fare;
    }

    public String getDriver() {
        return driver;
    }

    public String getDestination() {
        return destination;
    }

    public int getSeats() {
        return seats;
    }

    public double getFare() {
        return fare;
    }

    public boolean bookSeat() {
        if (seats > 0) {
            seats--;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("Driver: %s, Destination: %s, Seats: %d, Fare: %.2f", driver, destination, seats, fare);
    }
}
