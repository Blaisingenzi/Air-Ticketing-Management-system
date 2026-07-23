package dao;

import java.util.Collections;
import java.util.List;
import model.Ticket;
import org.hibernate.*;

public class TicketDao {

    public Ticket save(Ticket ticket) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.save(ticket);
            tr.commit();
            ss.close();
            return ticket;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public Ticket update(Ticket ticket) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.update(ticket);
            tr.commit();
            ss.close();
            return ticket;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public Ticket delete(Ticket ticket) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            Ticket managed = (Ticket) ss.get(Ticket.class, ticket.getId());
            ss.delete(managed);
            tr.commit();
            ss.close();
            return ticket;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public Ticket findById(int id) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Ticket t = (Ticket) ss.get(Ticket.class, id);
            ss.close();
            return t;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public List<Ticket> findAll() {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            List<Ticket> list = ss.createQuery("FROM Ticket").list();
            ss.close();
            return list;
        } catch (Exception ex) { ex.printStackTrace(); }
        return Collections.EMPTY_LIST;
    }

    public List<Ticket> findByBookingId(int bookingId) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            List<Ticket> list = ss.createQuery("FROM Ticket t WHERE t.booking.id = :bid")
                .setParameter("bid", bookingId).list();
            ss.close();
            return list;
        } catch (Exception ex) { ex.printStackTrace(); }
        return Collections.EMPTY_LIST;
    }
}
