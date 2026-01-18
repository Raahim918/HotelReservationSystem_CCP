import java.util.*;
import java.util.stream.Collectors;

public class HotelChain {
    private String name;
    private List<Hotel> hotels;
    private List<Reservation> reservations;
    private List<ReserverPayer> payers;

    public HotelChain(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Hotel chain name cannot be null or empty");
        }
        this.name = name.trim();
        this.hotels = new ArrayList<>();
        this.reservations = new ArrayList<>();
        this.payers = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Hotel> getHotels() {
        return new ArrayList<>(hotels);
    }

    public void addHotel(Hotel hotel) {
        if (hotel == null) throw new IllegalArgumentException("Hotel cannot be null");
        if (hotels.contains(hotel)) throw new IllegalStateException("Hotel already exists");
        hotels.add(hotel);
    }

    public Optional<Hotel> findHotelByName(String hotelName) {
        return hotels.stream()
                .filter(h -> h.getName().equalsIgnoreCase(hotelName.trim()))
                .findFirst();
    }

    // NEW METHODS START HERE:
    public Reservation makeReservation(Hotel hotel, Guest guest, Room room, Date checkIn, Date checkOut) {
        Reservation res = new Reservation(guest, room, checkIn, checkOut);
        reservations.add(res);
        return res;
    }

    public void createReserverPayer(String cardNumber) {
        ReserverPayer rp = new ReserverPayer(cardNumber);
        payers.add(rp);
    }

    public void checkInGuest(int reservationNumber) {
        System.out.println("Guest checked in for reservation #" + reservationNumber);
    }

    public void checkOutGuest(int reservationNumber) {
        System.out.println("Guest checked out for reservation #" + reservationNumber);
    }

    public void cancelReservation(int reservationNumber) {
        System.out.println("Reservation #" + reservationNumber + " cancelled.");
    }

    public void displayAllHotels() {
        System.out.println("\n--- All Hotels in " + name + " ---");
        for (Hotel h : hotels) {
            System.out.println("- " + h.getName() + " (Rooms: " + h.getRooms().size() + ")");
        }
    }

    public void displayAllReservations() {
        System.out.println("\n--- All Reservations ---");
        for (Reservation r : reservations) {
            System.out.println(r);
        }
    }

    public int getTotalReservations() {
        return reservations.size();
    }

    @Override
    public String toString() {
        return "HotelChain{name='" + name + "', hotels=" + hotels.size() + 
               ", reservations=" + reservations.size() + "}";
    }
}