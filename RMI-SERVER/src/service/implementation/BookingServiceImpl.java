package service.implementation;

import dao.BookingDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Booking;
import service.BookingService;

public class BookingServiceImpl extends UnicastRemoteObject implements BookingService {

    private final BookingDao dao = new BookingDao();

    public BookingServiceImpl() throws RemoteException {}

    @Override
    public Booking saveBooking(Booking booking) throws RemoteException {
        return dao.save(booking);
    }

    @Override
    public Booking updateBooking(Booking booking) throws RemoteException {
        return dao.update(booking);
    }

    @Override
    public Booking deleteBooking(Booking booking) throws RemoteException {
        return dao.delete(booking);
    }

    @Override
    public Booking findBookingById(int id) throws RemoteException {
        return dao.findById(id);
    }

    @Override
    public List<Booking> findAllBookings() throws RemoteException {
        return dao.findAll();
    }

    @Override
    public Booking cancelBooking(int bookingId) throws RemoteException {
        return dao.cancelBooking(bookingId);
    }
}
