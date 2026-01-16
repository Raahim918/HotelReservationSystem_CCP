import java.util.Date;

public class Main {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("    HOTEL RESERVATION SYSTEM - CCP       ");
        System.out.println("    By: Syed Saad Luqman                 ");
        System.out.println("==========================================\n");

        // ============ 1. HOTEL CHAIN CREATE KARNA ============
        HotelChain luxuryChain = new HotelChain("Luxury Stays International");
        System.out.println("✅ Hotel Chain Initialized\n");

        // ============ 2. HOTELS CREATE KARNA ============
        Hotel hotel1 = new Hotel("Sea View Grand");
        Hotel hotel2 = new Hotel("Mountain Resort");
        Hotel hotel3 = new Hotel("City Center Plaza");

        // ============ 3. HOTELS KO CHAIN MEIN ADD KARNA ============
        luxuryChain.addHotel(hotel1);
        luxuryChain.addHotel(hotel2);
        luxuryChain.addHotel(hotel3);

        // ============ 4. ROOM TYPES CREATE KARNA ============
        RoomType singleType = new RoomType(RoomType.RoomKind.SINGLE, 100.0);
        RoomType doubleType = new RoomType(RoomType.RoomKind.DOUBLE, 150.0);
        RoomType suiteType = new RoomType(RoomType.RoomKind.SUITE, 300.0);

        // ============ 5. ROOMS CREATE KARNA ============
        Room room101 = new Room(101, singleType);
        Room room102 = new Room(102, doubleType);
        Room room201 = new Room(201, suiteType);
        Room room202 = new Room(202, doubleType);

        // ============ 6. ROOMS KO HOTELS MEIN ADD KARNA ============
        hotel1.addRoom(room101);
        hotel1.addRoom(room102);
        hotel2.addRoom(room201);
        hotel3.addRoom(room202);

        // ============ 7. GUESTS CREATE KARNA ============
        Guest guest1 = new Guest("Ali Ahmed", "Gulshan, Karachi");
        Guest guest2 = new Guest("Sara Khan", "DHA, Lahore");
        Guest guest3 = new Guest("Usman Malik", "Islamabad");

        // ============ 8. DATES CREATE KARNA ============
        Date today = new Date();
        Date tomorrow = new Date(today.getTime() + (1000 * 60 * 60 * 24)); // +1 day
        Date nextWeek = new Date(today.getTime() + (1000 * 60 * 60 * 24 * 7)); // +7 days

        // ============ 9. RESERVATIONS CREATE KARNA ============
        System.out.println("\n=== MAKING RESERVATIONS ===");
        
        // Reservation 1
        Reservation res1 = luxuryChain.makeReservation(hotel1, guest1, room101, today, tomorrow);
        
        // Reservation 2
        Reservation res2 = luxuryChain.makeReservation(hotel2, guest2, room201, tomorrow, nextWeek);
        
        // Reservation 3
        Reservation res3 = luxuryChain.makeReservation(hotel3, guest3, room202, today, nextWeek);

        // ============ 10. PAYER CREATE KARNA ============
        System.out.println("\n=== PAYMENT PROCESSING ===");
        luxuryChain.createReserverPayer("4111-1111-1111-1111");
        luxuryChain.createReserverPayer("5555-5555-5555-4444");

        // ============ 11. CHECK-IN / CHECK-OUT ============
        System.out.println("\n=== GUEST CHECK-IN ===");
        luxuryChain.checkInGuest(res1.getReservationNumber());
        luxuryChain.checkInGuest(res2.getReservationNumber());

        System.out.println("\n=== GUEST CHECK-OUT ===");
        luxuryChain.checkOutGuest(res1.getReservationNumber());

        // ============ 12. RESERVATION CANCEL KARNA ============
        System.out.println("\n=== CANCELLING RESERVATION ===");
        luxuryChain.cancelReservation(res3.getReservationNumber());

        // ============ 13. DISPLAY ALL INFO ============
        luxuryChain.displayAllHotels();
        luxuryChain.displayAllReservations();

        // ============ 14. FINAL SUMMARY ============
        System.out.println("\n==========================================");
        System.out.println("            SYSTEM SUMMARY                ");
        System.out.println("==========================================");
        System.out.println("Hotel Chain: " + luxuryChain.getName());
        System.out.println("Total Hotels: " + luxuryChain.getHotels().size());
        System.out.println("Total Reservations: " + luxuryChain.getTotalReservations());
        System.out.println("Status: ✅ SYSTEM OPERATIONAL");
        System.out.println("==========================================");
    }
}