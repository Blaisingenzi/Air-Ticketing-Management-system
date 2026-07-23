package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Booking;

public interface BookingService extends Remote {
    Booking saveBooking(Booking booking) throws RemoteException;
    Booking updateBooking(Booking booking) throws RemoteException;
    Booking deleteBooking(Booking booking) throws RemoteException;
    Booking findBookingById(int id) throws RemoteException;
    List<Booking> findAllBookings() throws RemoteException;
    Booking cancelBooking(int bookingId) throws RemoteException;
}
