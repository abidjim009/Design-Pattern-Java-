// Target Interface
interface FlightBooking {
    void bookFlight(String name, String source, String destination);
}

// Adaptee 1: SkyFly API
class SkyFlyAPi {
    public void bookTicket(String name, String source, String destination) {
        System.out.println("SkyFly Booking: " + name +
                " from " + source + " to " + destination);
    }
}

// Helper class for AirX API
class Location {
    String city;

    public Location(String city) {
        this.city = city;
    }
}

// Adaptee 2: AirX API
class AirXApi {
    public void reserve(String fullName, Location from, Location to, boolean includeMeal) {
        System.out.println("AirX Booking: " + fullName +
                " from " + from.city + " to " + to.city +
                " | Meal: " + includeMeal);
    }
}

// Adapter for SkyFly API
class SkyAdapter implements FlightBooking {

    private SkyFlyAPi skyFlyAPI;

    public SkyAdapter(SkyFlyAPi skyFlyAPI) {
        this.skyFlyAPI = skyFlyAPI;
    }

    @Override
    public void bookFlight(String name, String source, String destination) {
        skyFlyAPI.bookTicket(name, source, destination);
    }
}

// Adapter for AirX API
class AirXAdapter implements FlightBooking {

    private AirXApi airXApi;

    public AirXAdapter(AirXApi airXApi) {
        this.airXApi = airXApi;
    }

    @Override
    public void bookFlight(String name, String source, String destination) {
        Location from = new Location(source);
        Location to = new Location(destination);
        airXApi.reserve(name, from, to, true);
    }
}

// Main Class
public class Adapterdemoj {
    public static void main(String[] args) {

        // SkyFly booking
        FlightBooking skyBooking =
                new SkyAdapter(new SkyFlyAPi());
        skyBooking.bookFlight("Jim", "Dhaka", "Delhi");

        // AirX booking
        FlightBooking airXBooking =
                new AirXAdapter(new AirXApi());
        airXBooking.bookFlight("Abid", "Dhaka", "Dubai");
    }
}
