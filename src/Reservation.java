import java.util.Date;

public class Reservation {
    private static int nextId = 1;
    private int reservationNumber;
    private Guest guest;
    private Room room;
    private Date checkInDate;
    private Date checkOutDate;

    public Reservation(Guest guest, Room room, Date checkIn, Date checkOut) {
        this.reservationNumber = nextId++;
        this.guest = guest;
        this.room = room;
        this.checkInDate = checkIn;
        this.checkOutDate = checkOut;
    }

    public int getReservationNumber() {
        return reservationNumber;
    }

    @Override
    public String toString() {
        return "Reservation #" + reservationNumber + " for " + guest.getName() + 
               ", Room " + room.getRoomNumber() + ", " + checkInDate + " to " + checkOutDate;
    }
}