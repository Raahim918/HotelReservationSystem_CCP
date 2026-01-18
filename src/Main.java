import java.util.Date;
import java.util.Calendar;

public class Main {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println(" HOTEL RESERVATION SYSTEM - CCP ");
        System.out.println(" By: Syed Saad Luqman ");
        System.out.println("==========================================");

        // 1. Hotel Chain
        HotelChain luxuryChain = new HotelChain("Luxury Stays International");
        System.out.println("Hotel Chain Initialized\n");

        // 2. Hotels
        Hotel hotel1 = new Hotel("Sea View Grand");
        Hotel hotel2 = new Hotel("Mountain Resort");
        Hotel hotel3 = new Hotel("City Center Plaza");

        luxuryChain.addHotel(hotel1);
        luxuryChain.addHotel(hotel2);
        luxuryChain.addHotel(hotel3);

        // 3. Room Types
        RoomType singleType = new RoomType(RoomType.RoomKind.SINGLE, 100.0);
        RoomType doubleType = new RoomType(RoomType.RoomKind.DOUBLE, 150.0);
        RoomType suiteType = new RoomType(RoomType.RoomKind.SUITE, 300.0);

        // 4. Rooms
        Room room101 = new Room(101, singleType);
        Room room102 = new Room(102, doubleType);
        Room room201 = new Room(201, suiteType);
        Room room202 = new Room(202, doubleType);

        hotel1.addRoom(room101);
        hotel1.addRoom(room102);
        hotel2.addRoom(room201);
        hotel3.addRoom(room202);

        // 5. Guests
        Guest guest1 = new Guest("Ali Khan", "ali@email.com");
        Guest guest2 = new Guest("Sara Ahmed", "sara@email.com");
        Guest guest3 = new Guest("John Doe", "john@email.com");

        // 6. Dates
        Date today = new Date();
        Calendar cal = Calendar.getInstance();
        cal.setTime(today);
        cal.add(Calendar.DATE, 1);
        Date tomorrow = cal.getTime();
        cal.add(Calendar.DATE, 6);
        Date nextWeek = cal.getTime();

        // 7. Reservations
        System.out.println("Making reservations...");
        Reservation res1 = luxuryChain.makeReservation(hotel1, guest1, room101, today, tomorrow);
        Reservation res2 = luxuryChain.makeReservation(hotel2, guest2, room201, tomorrow, nextWeek);
        Reservation res3 = luxuryChain.makeReservation(hotel3, guest3, room202, today, nextWeek);

        // 8. Payment
        luxuryChain.createReserverPayer("4111-1111-1111-1111");
        luxuryChain.createReserverPayer("5555-5555-5555-4444");

        // 9. Check-in/out
        luxuryChain.checkInGuest(res1.getReservationNumber());
        luxuryChain.checkInGuest(res2.getReservationNumber());
        luxuryChain.checkOutGuest(res1.getReservationNumber());

        // 10. Cancel one reservation
        luxuryChain.cancelReservation(res3.getReservationNumber());

        // 11. Display all
        luxuryChain.displayAllHotels();
        luxuryChain.displayAllReservations();

        // 12. Final summary
        System.out.println("\n==========================================");
        System.out.println(" SUMMARY ");
        System.out.println("==========================================");
        System.out.println("Total Hotels: " + luxuryChain.getHotels().size());
        System.out.println("Total Reservations: " + luxuryChain.getTotalReservations());
        System.out.println("Program completed successfully.");
        System.out.println("==========================================");
    }
}





