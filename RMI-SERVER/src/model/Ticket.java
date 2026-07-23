package model;

import java.io.Serializable;
import java.time.LocalDate;
import javax.persistence.*;

@Entity
@Table(name = "ticket")
public class Ticket implements Serializable {

    private static final long serialVersionUID = 500L;

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private int id;
    @Column(name = "ticket_number", unique = true) private String ticketNumber;
    @Column(name = "seat_number") private String seatNumber;
    private double price;
    @Column(name = "issue_date") private LocalDate issueDate;
    @Enumerated(EnumType.STRING) @Column(name = "ticket_class") private ETicketClass ticketClass;
    @Enumerated(EnumType.STRING) private ETicketStatus status;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "booking_id")
    private Booking booking;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "passenger_id")
    private Passenger passenger;

    public Ticket() {}
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTicketNumber() { return ticketNumber; }
    public void setTicketNumber(String ticketNumber) { this.ticketNumber = ticketNumber; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public LocalDate getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }
    public ETicketClass getTicketClass() { return ticketClass; }
    public void setTicketClass(ETicketClass ticketClass) { this.ticketClass = ticketClass; }
    public ETicketStatus getStatus() { return status; }
    public void setStatus(ETicketStatus status) { this.status = status; }
    public Booking getBooking() { return booking; }
    public void setBooking(Booking booking) { this.booking = booking; }
    public Passenger getPassenger() { return passenger; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }
    @Override public String toString() { return ticketNumber; }
}
