import java.util.ArrayList;
import java.util.List;

public class RideManager {
    private final List<Ride> rides = new ArrayList<>();

    public void addRide(Ride ride) {
        rides.add(ride);
    }

    public List<Ride> getRides() {
        return new ArrayList<>(rides);
    }

    public boolean bookRide(int id) {
        if (id < 0 || id >= rides.size()) {
            return false;
        }
        Ride ride = rides.get(id);
        return ride.bookSeat();
    }
}
