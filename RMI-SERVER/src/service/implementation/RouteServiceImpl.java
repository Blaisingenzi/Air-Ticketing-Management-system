package service.implementation;

import dao.RouteDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Route;
import service.RouteService;

public class RouteServiceImpl extends UnicastRemoteObject implements RouteService {

    private final RouteDao dao = new RouteDao();

    public RouteServiceImpl() throws RemoteException {}

    @Override
    public Route saveRoute(Route route) throws RemoteException {
        return dao.save(route);
    }

    @Override
    public Route updateRoute(Route route) throws RemoteException {
        return dao.update(route);
    }

    @Override
    public Route deleteRoute(Route route) throws RemoteException {
        return dao.delete(route);
    }

    @Override
    public Route findRouteById(int id) throws RemoteException {
        return dao.findById(id);
    }

    @Override
    public List<Route> findAllRoutes() throws RemoteException {
        return dao.findAll();
    }

    @Override
    public boolean hasActiveFlights(int routeId) throws RemoteException {
        return dao.hasActiveFlights(routeId);
    }
}
