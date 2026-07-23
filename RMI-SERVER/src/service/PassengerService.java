package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Passenger;

public interface PassengerService extends Remote {
    Passenger savePassenger(Passenger passenger) throws RemoteException;
    Passenger updatePassenger(Passenger passenger) throws RemoteException;
    Passenger deletePassenger(Passenger passenger) throws RemoteException;
    Passenger findPassengerById(int id) throws RemoteException;
    Passenger findByUsername(String username) throws RemoteException;
    List<Passenger> findAllPassengers() throws RemoteException;
    boolean isPassportUnique(String passport, int excludeId) throws RemoteException;
    boolean hasBookings(int passengerId) throws RemoteException;
    // Auth
    Passenger login(String username, String password) throws RemoteException;
    boolean verifyOtp(int passengerId, String otp) throws RemoteException;
}
