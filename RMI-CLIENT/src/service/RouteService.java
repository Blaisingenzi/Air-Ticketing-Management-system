package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Route;

public interface RouteService extends Remote {
    Route saveRoute(Route route) throws RemoteException;
    Route updateRoute(Route route) throws RemoteException;
    Route deleteRoute(Route route) throws RemoteException;
    Route findRouteById(int id) throws RemoteException;
    List<Route> findAllRoutes() throws RemoteException;
    boolean hasActiveFlights(int routeId) throws RemoteException;
}
