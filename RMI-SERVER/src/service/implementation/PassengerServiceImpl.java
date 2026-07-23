package service.implementation;

import dao.PassengerDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.time.LocalDate;
import java.util.List;
import java.util.Random;
import model.Passenger;
import notification.OtpNotificationProducer;
import org.mindrot.jbcrypt.BCrypt;
import service.PassengerService;

public class PassengerServiceImpl extends UnicastRemoteObject implements PassengerService {

    private final PassengerDao dao = new PassengerDao();

    public PassengerServiceImpl() throws RemoteException {}

    @Override
    public Passenger savePassenger(Passenger passenger) throws RemoteException {
        passenger.setPasswordHash(BCrypt.hashpw(passenger.getPasswordHash(), BCrypt.gensalt()));
        return dao.save(passenger);
    }

    @Override
    public Passenger updatePassenger(Passenger passenger) throws RemoteException {
        return dao.update(passenger);
    }

    @Override
    public Passenger deletePassenger(Passenger passenger) throws RemoteException {
        return dao.delete(passenger);
    }

    @Override
    public Passenger findPassengerById(int id) throws RemoteException {
        return dao.findById(id);
    }

    @Override
    public Passenger findByUsername(String username) throws RemoteException {
        return dao.findByUsername(username);
    }

    @Override
    public List<Passenger> findAllPassengers() throws RemoteException {
        return dao.findAll();
    }

    @Override
    public boolean isPassportUnique(String passport, int excludeId) throws RemoteException {
        return dao.isPassportUnique(passport, excludeId);
    }

    @Override
    public boolean hasBookings(int passengerId) throws RemoteException {
        return dao.hasBookings(passengerId);
    }

    @Override
    public Passenger login(String username, String password) throws RemoteException {
        System.out.println("[LOGIN] Attempting login for username: " + username);

        Passenger p = dao.findByUsername(username);

        if (p == null) {
            System.out.println("[LOGIN] FAILED - No user found with username: " + username);
            return null;
        }

        System.out.println("[LOGIN] User found: " + p.getFullName());
        System.out.println("[LOGIN] Account locked: " + p.isAccountLocked());
        System.out.println("[LOGIN] Stored hash: " + p.getPasswordHash());
        System.out.println("[LOGIN] Password entered: " + password);

        if (p.isAccountLocked()) {
            System.out.println("[LOGIN] FAILED - Account is locked.");
            return null;
        }

        boolean passwordMatch = BCrypt.checkpw(password, p.getPasswordHash());
        System.out.println("[LOGIN] Password match: " + passwordMatch);

        if (!passwordMatch) {
            System.out.println("[LOGIN] FAILED - Wrong password.");
            return null;
        }

        // Generate OTP
        String otp = String.valueOf(100000 + new Random().nextInt(900000));
        p.setOtpCode(otp);
        p.setOtpExpiry(LocalDate.now().plusDays(1));
        p.setFailedOtpAttempts(0);
        dao.update(p);

        System.out.println("[LOGIN] SUCCESS - OTP generated: " + otp);
        OtpNotificationProducer.publishOtpEvent(p.getEmail(), otp);
        return p;
    }

    @Override
    public boolean verifyOtp(int passengerId, String otp) throws RemoteException {
        Passenger p = dao.findById(passengerId);
        if (p == null || p.getOtpCode() == null) return false;
        if (p.getOtpExpiry() != null && LocalDate.now().isAfter(p.getOtpExpiry())) {
            return false;
        }
        if (!p.getOtpCode().equals(otp)) {
            p.setFailedOtpAttempts(p.getFailedOtpAttempts() + 1);
            if (p.getFailedOtpAttempts() >= 5) {
                p.setAccountLocked(true);
            }
            dao.update(p);
            return false;
        }
        p.setOtpCode(null);
        p.setFailedOtpAttempts(0);
        dao.update(p);
        return true;
    }
}
