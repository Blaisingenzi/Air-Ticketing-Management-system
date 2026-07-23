package service.implementation;

import dao.FlightDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Flight;
import service.FlightService;

public class FlightServiceImpl extends UnicastRemoteObject implements FlightService {

    private final FlightDao dao = new FlightDao();

    public FlightServiceImpl() throws RemoteException {}

    @Override
    public Flight saveFlight(Flight flight) throws RemoteException {
        return dao.save(flight);
    }

    @Override
    public Flight updateFlight(Flight flight) throws RemoteException {
        return dao.update(flight);
    }

    @Override
    public Flight deleteFlight(Flight flight) throws RemoteException {
        return dao.delete(flight);
    }

    @Override
    public Flight findFlightById(int id) throws RemoteException {
        return dao.findById(id);
    }

    @Override
    public List<Flight> findAllFlights() throws RemoteException {
        return dao.findAll();
    }

    @Override
    public boolean hasActiveBookings(int flightId) throws RemoteException {
        return dao.hasActiveBookings(flightId);
    }
}
