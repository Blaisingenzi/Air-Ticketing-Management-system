package controller;

import dao.HibernateUtil;
import java.io.OutputStream;
import java.io.PrintStream;
import java.time.LocalDate;
import model.ERole;
import model.Passenger;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.mindrot.jbcrypt.BCrypt;

public class DebugSeeder {

    private static final PrintStream NULL_STREAM = new PrintStream(new OutputStream() {
        public void write(int b) {}
        public void write(byte[] b, int off, int len) {}
    });

    public static void main(String[] args) {
        System.setErr(NULL_STREAM);
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.createQuery("DELETE FROM Ticket").executeUpdate();
            ss.createQuery("DELETE FROM Booking").executeUpdate();
            ss.createSQLQuery("DELETE FROM booking_passenger").executeUpdate();
            ss.createQuery("DELETE FROM Passenger").executeUpdate();
            tr.commit();
            ss.close();

            String rawPassword = "Admin@1234";
            String hash = BCrypt.hashpw(rawPassword, BCrypt.gensalt(10));

            Passenger admin = new Passenger();
            admin.setFullName("System Administrator");
            admin.setDateOfBirth(LocalDate.of(1990, 1, 1));
            admin.setNationality("Rwandan");
            admin.setPassportNumber("RW00000001");
            admin.setEmail("blaisingenzi@gmail.com");
            admin.setPhoneNumber("+250788000001");
            admin.setUsername("admin");
            admin.setPasswordHash(hash);
            admin.setRole(ERole.ADMIN);
            admin.setAccountLocked(false);
            admin.setFailedOtpAttempts(0);

            Session ss2 = HibernateUtil.getSessionFactory().openSession();
            Transaction tr2 = ss2.beginTransaction();
            ss2.save(admin);
            tr2.commit();
            ss2.close();

            System.out.println("====================================");
            System.out.println("  Admin created fresh!              ");
            System.out.println("  Username : admin                  ");
            System.out.println("  Password : Admin@1234             ");
            System.out.println("====================================");

        } catch (Exception ex) {
            System.out.println("[ERROR] DebugSeeder failed: " + ex.getMessage());
        }
        System.exit(0);
    }
}
