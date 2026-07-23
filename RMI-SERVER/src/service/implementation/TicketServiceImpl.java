package service.implementation;

import dao.TicketDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Ticket;
import service.TicketService;

public class TicketServiceImpl extends UnicastRemoteObject implements TicketService {

    private final TicketDao dao = new TicketDao();

    public TicketServiceImpl() throws RemoteException {}

    @Override
    public Ticket saveTicket(Ticket ticket) throws RemoteException {
        return dao.save(ticket);
    }

    @Override
    public Ticket updateTicket(Ticket ticket) throws RemoteException {
        return dao.update(ticket);
    }

    @Override
    public Ticket deleteTicket(Ticket ticket) throws RemoteException {
        return dao.delete(ticket);
    }

    @Override
    public Ticket findTicketById(int id) throws RemoteException {
        return dao.findById(id);
    }

    @Override
    public List<Ticket> findAllTickets() throws RemoteException {
        return dao.findAll();
    }

    @Override
    public List<Ticket> findTicketsByBookingId(int bookingId) throws RemoteException {
        return dao.findByBookingId(bookingId);
    }
}
