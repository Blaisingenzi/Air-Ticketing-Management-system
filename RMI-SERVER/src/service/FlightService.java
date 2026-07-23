package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Flight;

public interface FlightService extends Remote {
    Flight saveFlight(Flight flight) throws RemoteException;
    Flight updateFlight(Flight flight) throws RemoteException;
    Flight deleteFlight(Flight flight) throws RemoteException;
    Flight findFlightById(int id) throws RemoteException;
    List<Flight> findAllFlights() throws RemoteException;
    boolean hasActiveBookings(int flightId) throws RemoteException;
}
