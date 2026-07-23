package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;

@Entity
@Table(name = "route")
public class Route implements Serializable {

    private static final long serialVersionUID = 300L;

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private int id;
    @Column(name = "origin_code", length = 100) private String originCode;
    @Column(name = "destination_code", length = 100) private String destinationCode;
    @Column(name = "distance_km") private double distanceKm;
    @Column(name = "duration_minutes") private int durationMinutes;
    @Column(name = "fare_multiplier") private double fareMultiplier;

    @OneToMany(mappedBy = "route", fetch = FetchType.LAZY)
    private List<Flight> flights = new ArrayList<>();

    public Route() {}
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getOriginCode() { return originCode; }
    public void setOriginCode(String originCode) { this.originCode = originCode; }
    public String getDestinationCode() { return destinationCode; }
    public void setDestinationCode(String destinationCode) { this.destinationCode = destinationCode; }
    public double getDistanceKm() { return distanceKm; }
    public void setDistanceKm(double distanceKm) { this.distanceKm = distanceKm; }
    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
    public double getFareMultiplier() { return fareMultiplier; }
    public void setFareMultiplier(double fareMultiplier) { this.fareMultiplier = fareMultiplier; }
    public List<Flight> getFlights() { return flights; }
    public void setFlights(List<Flight> flights) { this.flights = flights; }
    @Override public String toString() { return originCode + " → " + destinationCode; }
}
