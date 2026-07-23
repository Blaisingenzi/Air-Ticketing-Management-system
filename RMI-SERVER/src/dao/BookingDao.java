package dao;

import java.util.Collections;
import java.util.List;
import model.Booking;
import model.Flight;
import org.hibernate.*;

public class BookingDao {

    public Booking save(Booking booking) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.save(booking);
            // update available seats on flight
            Flight f = (Flight) ss.get(Flight.class, booking.getFlight().getId());
            f.setAvailableSeats(f.getAvailableSeats() - booking.getSeatsReserved());
            ss.update(f);
            tr.commit();
            ss.close();
            return booking;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public Booking update(Booking booking) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.update(booking);
            tr.commit();
            ss.close();
            return booking;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public Booking delete(Booking booking) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            Booking managed = (Booking) ss.get(Booking.class, booking.getId());
            ss.delete(managed);
            tr.commit();
            ss.close();
            return booking;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public Booking findById(int id) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Booking b = (Booking) ss.get(Booking.class, id);
            ss.close();
            return b;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public List<Booking> findAll() {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            List<Booking> list = ss.createQuery("FROM Booking").list();
            ss.close();
            return list;
        } catch (Exception ex) { ex.printStackTrace(); }
        return Collections.EMPTY_LIST;
    }

    public Booking cancelBooking(int bookingId) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            Booking b = (Booking) ss.get(Booking.class, bookingId);
            b.setStatus(model.EBookingStatus.CANCELLED);
            Flight f = (Flight) ss.get(Flight.class, b.getFlight().getId());
            f.setAvailableSeats(f.getAvailableSeats() + b.getSeatsReserved());
            ss.update(b);
            ss.update(f);
            tr.commit();
            ss.close();
            return b;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }
}
