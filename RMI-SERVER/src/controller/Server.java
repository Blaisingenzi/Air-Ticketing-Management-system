package controller;

import java.io.OutputStream;
import java.io.PrintStream;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import notification.OtpNotificationConsumer;
import service.implementation.*;

public class Server {

    private static final PrintStream NULL_STREAM = new PrintStream(new OutputStream() {
        public void write(int b) {}
        public void write(byte[] b, int off, int len) {}
    });

    public static void main(String[] args) {
        System.setErr(NULL_STREAM);

        try {
            System.setProperty("java.rmi.server.hostname", "127.0.0.1");

            
            System.out.println("  Air Ticketing RMI Server Running on port 5050     ");
            
            
            
            Thread consumerThread = new Thread(new OtpNotificationConsumer());
            consumerThread.setDaemon(true);
            consumerThread.start();

            Registry registry = LocateRegistry.createRegistry(5050);
            registry.rebind("flight-service",    new FlightServiceImpl());
            registry.rebind("passenger-service", new PassengerServiceImpl());
            registry.rebind("booking-service",   new BookingServiceImpl());
            registry.rebind("ticket-service",    new TicketServiceImpl());
            registry.rebind("route-service",     new RouteServiceImpl());

            synchronized (Server.class) {
                Server.class.wait();
            }

        } catch (Exception ex) {
            System.out.println("[ERROR] Server failed to start: " + ex.getMessage());
        }
    }
}
