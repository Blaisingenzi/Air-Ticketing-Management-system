package dao;

import java.util.Collections;
import java.util.List;
import model.Passenger;
import org.hibernate.*;

public class PassengerDao {

    public Passenger save(Passenger p) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.save(p);
            tr.commit();
            ss.close();
            return p;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public Passenger update(Passenger p) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.update(p);
            tr.commit();
            ss.close();
            return p;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public Passenger delete(Passenger p) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            Passenger managed = (Passenger) ss.get(Passenger.class, p.getId());
            ss.delete(managed);
            tr.commit();
            ss.close();
            return p;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public Passenger findById(int id) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Passenger p = (Passenger) ss.get(Passenger.class, id);
            ss.close();
            return p;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public Passenger findByUsername(String username) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Passenger p = (Passenger) ss.createQuery("FROM Passenger WHERE username = :u")
                .setParameter("u", username).uniqueResult();
            ss.close();
            return p;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public boolean isPassportUnique(String passport, int excludeId) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Long count = (Long) ss.createQuery(
                "SELECT COUNT(p) FROM Passenger p WHERE p.passportNumber = :pp AND p.id != :id")
                .setParameter("pp", passport).setParameter("id", excludeId).uniqueResult();
            ss.close();
            return count == 0;
        } catch (Exception ex) { ex.printStackTrace(); }
        return false;
    }

    public boolean hasBookings(int passengerId) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Long count = (Long) ss.createQuery(
                "SELECT COUNT(b) FROM Booking b JOIN b.passengers p WHERE p.id = :pid")
                .setParameter("pid", passengerId).uniqueResult();
            ss.close();
            return count != null && count > 0;
        } catch (Exception ex) { ex.printStackTrace(); }
        return false;
    }

    public List<Passenger> findAll() {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            List<Passenger> list = ss.createQuery("FROM Passenger").list();
            ss.close();
            return list;
        } catch (Exception ex) { ex.printStackTrace(); }
        return Collections.EMPTY_LIST;
    }
}
