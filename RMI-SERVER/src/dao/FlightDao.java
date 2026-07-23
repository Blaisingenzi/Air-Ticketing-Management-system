package dao;

import java.util.Collections;
import java.util.List;
import model.Flight;
import org.hibernate.*;

public class FlightDao {

    public Flight save(Flight flight) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.save(flight);
            tr.commit();
            ss.close();
            return flight;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public Flight update(Flight flight) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.update(flight);
            tr.commit();
            ss.close();
            return flight;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public Flight delete(Flight flight) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            Flight managed = (Flight) ss.get(Flight.class, flight.getId());
            ss.delete(managed);
            tr.commit();
            ss.close();
            return flight;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public Flight findById(int id) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Flight f = (Flight) ss.get(Flight.class, id);
            ss.close();
            return f;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public List<Flight> findAll() {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            List<Flight> list = ss.createQuery("FROM Flight").list();
            ss.close();
            return list;
        } catch (Exception ex) { ex.printStackTrace(); }
        return Collections.EMPTY_LIST;
    }

    public boolean hasActiveBookings(int flightId) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Long count = (Long) ss.createQuery(
                "SELECT COUNT(b) FROM Booking b WHERE b.flight.id = :fid AND b.status IN ('PENDING','CONFIRMED','CHECKED_IN')")
                .setParameter("fid", flightId).uniqueResult();
            ss.close();
            return count != null && count > 0;
        } catch (Exception ex) { ex.printStackTrace(); }
        return false;
    }
}
