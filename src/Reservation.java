import java.util.Date;

public class Reservation {
    private int reservationNumber;
    private Date reservationDate;
    private Date startDate;
    private Date endDate;
    private Guest guest;
    private Room room;

    public Reservation(int reservationNumber, Guest guest, Room room, Date startDate, Date endDate) {
        this.reservationNumber = reservationNumber;
        this.guest = guest;
        this.room = room;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reservationDate = new Date();
    }

    public int getReservationNumber() { return reservationNumber; }
    public Guest getGuest() { return guest; }
    public Room getRoom() { return room; }
}