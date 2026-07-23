package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Ticket;

public interface TicketService extends Remote {
    Ticket saveTicket(Ticket ticket) throws RemoteException;
    Ticket updateTicket(Ticket ticket) throws RemoteException;
    Ticket deleteTicket(Ticket ticket) throws RemoteException;
    Ticket findTicketById(int id) throws RemoteException;
    List<Ticket> findAllTickets() throws RemoteException;
    List<Ticket> findTicketsByBookingId(int bookingId) throws RemoteException;
}
