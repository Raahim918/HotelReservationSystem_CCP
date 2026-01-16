import java.util.ArrayList;
import java.util.List;

public class HotelChain {
    private String name;
    private List<Hotel> hotels;
    private List<Reservation> allReservations;
    private int nextReservationNumber = 1;

    // Constructor
    public HotelChain(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Hotel chain name cannot be empty");
        }
        this.name = name;
        this.hotels = new ArrayList<>();
        this.allReservations = new ArrayList<>();
        System.out.println("Hotel Chain Created: " + name);
    }

    // 1. Hotel add karne ka method
    public void addHotel(Hotel hotel) {
        if (hotel == null) {
            throw new IllegalArgumentException("Hotel cannot be null");
        }
        hotels.add(hotel);
        System.out.println("✓ Hotel added: " + hotel.getName());
    }

    // 2. Reservation banane ka method
    public Reservation makeReservation(Hotel hotel, Guest guest, Room room, java.util.Date startDate, java.util.Date endDate) {
        // Validation
        if (hotel == null) throw new IllegalArgumentException("Hotel required");
        if (guest == null) throw new IllegalArgumentException("Guest required");
        if (room == null) throw new IllegalArgumentException("Room required");
        if (startDate == null) throw new IllegalArgumentException("Start date required");
        if (endDate == null) throw new IllegalArgumentException("End date required");
        if (endDate.before(startDate)) throw new IllegalArgumentException("End date must be after start date");

        // Check if room belongs to hotel
        boolean roomFound = false;
        for (Room hotelRoom : hotel.getAllRooms()) {
            if (hotelRoom.getNumber() == room.getNumber()) {
                roomFound = true;
                break;
            }
        }
        
        if (!roomFound) {
            throw new IllegalArgumentException("Room does not belong to this hotel");
        }

        // Create reservation
        Reservation reservation = new Reservation(nextReservationNumber, guest, room, startDate, endDate);
        nextReservationNumber++;
        allReservations.add(reservation);
        
        System.out.println("✓ Reservation #" + reservation.getReservationNumber() + 
                          " created for " + guest.getName() + 
                          " at " + hotel.getName());
        return reservation;
    }

    // 3. Reservation cancel karne ka method
    public boolean cancelReservation(int reservationNumber) {
        for (Reservation reservation : allReservations) {
            if (reservation.getReservationNumber() == reservationNumber) {
                allReservations.remove(reservation);
                System.out.println("✓ Reservation #" + reservationNumber + " cancelled");
                return true;
            }
        }
        System.out.println("✗ Reservation #" + reservationNumber + " not found");
        return false;
    }

    // 4. Guest check-in karne ka method
    public void checkInGuest(int reservationNumber) {
        Reservation reservation = findReservation(reservationNumber);
        if (reservation != null) {
            System.out.println("✓ Guest " + reservation.getGuest().getName() + 
                             " checked in for Reservation #" + reservationNumber);
        } else {
            System.out.println("✗ Reservation #" + reservationNumber + " not found for check-in");
        }
    }

    // 5. Guest check-out karne ka method
    public void checkOutGuest(int reservationNumber) {
        Reservation reservation = findReservation(reservationNumber);
        if (reservation != null) {
            System.out.println("✓ Guest " + reservation.getGuest().getName() + 
                             " checked out from Reservation #" + reservationNumber);
        } else {
            System.out.println("✗ Reservation #" + reservationNumber + " not found for check-out");
        }
    }

    // 6. ReserverPayer banane ka method
    public ReserverPayer createReserverPayer(String creditCardDetails) {
        ReserverPayer payer = new ReserverPayer(creditCardDetails);
        System.out.println("✓ Payer created with card: " + payer.getCreditCardDetails());
        return payer;
    }

    // Helper method: Find reservation by number
    private Reservation findReservation(int reservationNumber) {
        for (Reservation reservation : allReservations) {
            if (reservation.getReservationNumber() == reservationNumber) {
                return reservation;
            }
        }
        return null;
    }

    // 7. Hotel list dekhene ka method
    public void displayAllHotels() {
        System.out.println("\n=== Hotels in " + name + " Chain ===");
        if (hotels.isEmpty()) {
            System.out.println("No hotels in chain");
        } else {
            for (int i = 0; i < hotels.size(); i++) {
                Hotel hotel = hotels.get(i);
                System.out.println((i + 1) + ". " + hotel.getName() + 
                                 " (Rooms: " + hotel.getTotalRooms() + ")");
            }
        }
    }

    // 8. Reservations list dekhene ka method (COMPLETE VERSION)
    public void displayAllReservations() {
        System.out.println("\n=== All Reservations ===");
        if (allReservations.isEmpty()) {
            System.out.println("No reservations");
        } else {
            for (Reservation res : allReservations) {
                System.out.println("#" + res.getReservationNumber() + 
                                 " - " + res.getGuest().getName() + 
                                 " - Room " + res.getRoom().getNumber() +
                                 " - " + res.getRoom().getRoomType().getKind());
            }
        }
    }

    // Getters
    public String getName() {
        return name;
    }

    public List<Hotel> getHotels() {
        return new ArrayList<>(hotels);
    }

    public int getTotalReservations() {
        return allReservations.size();
    }
}