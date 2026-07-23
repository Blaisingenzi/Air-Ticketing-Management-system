package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;

@Entity
@Table(name = "booking")
public class Booking implements Serializable {

    private static final long serialVersionUID = 400L;

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private int id;
    @Column(name = "booking_reference", unique = true) private String bookingReference;
    @Column(name = "booking_date") private LocalDateTime bookingDate;
    @Column(name = "seats_reserved") private int seatsReserved;
    @Column(name = "total_amount") private double totalAmount;
    @Enumerated(EnumType.STRING) @Column(name = "status") private EBookingStatus status;
    @Enumerated(EnumType.STRING) @Column(name = "ticket_class") private ETicketClass ticketClass;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "flight_id")
    private Flight flight;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "booking_passenger",
        joinColumns = @JoinColumn(name = "booking_id"),
        inverseJoinColumns = @JoinColumn(name = "passenger_id"))
    private List<Passenger> passengers = new ArrayList<>();

    @OneToMany(mappedBy = "booking", fetch = FetchType.LAZY)
    private List<Ticket> tickets = new ArrayList<>();

    public Booking() {}
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getBookingReference() { return bookingReference; }
    public void setBookingReference(String bookingReference) { this.bookingReference = bookingReference; }
    public LocalDateTime getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDateTime bookingDate) { this.bookingDate = bookingDate; }
    public int getSeatsReserved() { return seatsReserved; }
    public void setSeatsReserved(int seatsReserved) { this.seatsReserved = seatsReserved; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public EBookingStatus getStatus() { return status; }
    public void setStatus(EBookingStatus status) { this.status = status; }
    public ETicketClass getTicketClass() { return ticketClass; }
    public void setTicketClass(ETicketClass ticketClass) { this.ticketClass = ticketClass; }
    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }
    public List<Passenger> getPassengers() { return passengers; }
    public void setPassengers(List<Passenger> passengers) { this.passengers = passengers; }
    public List<Ticket> getTickets() { return tickets; }
    public void setTickets(List<Ticket> tickets) { this.tickets = tickets; }
    @Override public String toString() { return bookingReference; }
}
