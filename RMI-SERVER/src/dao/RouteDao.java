package dao;

import java.util.Collections;
import java.util.List;
import model.Route;
import org.hibernate.*;

public class RouteDao {

    public Route save(Route route) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.save(route);
            tr.commit();
            ss.close();
            return route;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public Route update(Route route) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.update(route);
            tr.commit();
            ss.close();
            return route;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public Route delete(Route route) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            Route managed = (Route) ss.get(Route.class, route.getId());
            ss.delete(managed);
            tr.commit();
            ss.close();
            return route;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public Route findById(int id) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Route r = (Route) ss.get(Route.class, id);
            ss.close();
            return r;
        } catch (Exception ex) { ex.printStackTrace(); }
        return null;
    }

    public List<Route> findAll() {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            List<Route> list = ss.createQuery("FROM Route").list();
            ss.close();
            return list;
        } catch (Exception ex) { ex.printStackTrace(); }
        return Collections.EMPTY_LIST;
    }

    public boolean hasActiveFlights(int routeId) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Long count = (Long) ss.createQuery(
                "SELECT COUNT(f) FROM Flight f WHERE f.route.id = :rid AND f.status != 'CANCELLED'")
                .setParameter("rid", routeId).uniqueResult();
            ss.close();
            return count != null && count > 0;
        } catch (Exception ex) { ex.printStackTrace(); }
        return false;
    }
}
