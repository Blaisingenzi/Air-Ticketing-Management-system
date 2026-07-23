package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;

@Entity
@Table(name = "flight")
public class Flight implements Serializable {

    private static final long serialVersionUID = 200L;

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private int id;
    @Column(name = "flight_number", unique = true) private String flightNumber;
    @Column(name = "aircraft_type") private String aircraftType;
    @Column(name = "departure_time") private LocalDateTime departureTime;
    @Column(name = "arrival_time") private LocalDateTime arrivalTime;
    @Column(name = "total_seats") private int totalSeats;
    @Column(name = "available_seats") private int availableSeats;
    @Column(name = "base_fare") private double baseFare;
    @Enumerated(EnumType.STRING) @Column(name = "status") private EFlightStatus status;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "route_id")
    private Route route;

    @OneToMany(mappedBy = "flight", fetch = FetchType.LAZY)
    private List<Booking> bookings = new ArrayList<>();

    public Flight() {}
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }
    public String getAircraftType() { return aircraftType; }
    public void setAircraftType(String aircraftType) { this.aircraftType = aircraftType; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
    public double getBaseFare() { return baseFare; }
    public void setBaseFare(double baseFare) { this.baseFare = baseFare; }
    public EFlightStatus getStatus() { return status; }
    public void setStatus(EFlightStatus status) { this.status = status; }
    public Route getRoute() { return route; }
    public void setRoute(Route route) { this.route = route; }
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }
    @Override public String toString() { return flightNumber + " (" + (route != null ? route.toString() : "") + ")"; }
}
