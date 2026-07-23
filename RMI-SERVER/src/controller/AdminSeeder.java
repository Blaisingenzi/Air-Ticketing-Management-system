package controller;

import dao.PassengerDao;
import java.io.OutputStream;
import java.io.PrintStream;
import java.time.LocalDate;
import model.ERole;
import model.Passenger;
import org.mindrot.jbcrypt.BCrypt;

public class AdminSeeder {

    private static final PrintStream NULL_STREAM = new PrintStream(new OutputStream() {
        public void write(int b) {}
        public void write(byte[] b, int off, int len) {}
    });

    public static void main(String[] args) {
        System.setErr(NULL_STREAM);
        try {
            PassengerDao dao = new PassengerDao();
            Passenger existing = dao.findByUsername("admin");
            if (existing != null) {
                existing.setPasswordHash(BCrypt.hashpw("admin@1234", BCrypt.gensalt()));
                existing.setAccountLocked(false);
                existing.setFailedOtpAttempts(0);
                existing.setOtpCode(null);
                dao.update(existing);
                System.out.println("====================================");
                System.out.println("  Admin password reset!             ");
                System.out.println("  Username : admin                  ");
                System.out.println("  Password : admin@1234             ");
                System.out.println("====================================");
            } else {
                Passenger admin = new Passenger();
                admin.setFullName("System Administrator");
                admin.setDateOfBirth(LocalDate.of(1990, 1, 1));
                admin.setNationality("Rwandan");
                admin.setPassportNumber("RW00000001");
                admin.setEmail("blaisingenzi@gmail.com");
                admin.setPhoneNumber("+250788000001");
                admin.setUsername("admin");
                admin.setPasswordHash(BCrypt.hashpw("admin@1234", BCrypt.gensalt()));
                admin.setRole(ERole.ADMIN);
                admin.setAccountLocked(false);
                admin.setFailedOtpAttempts(0);
                Passenger saved = dao.save(admin);
                if (saved != null) {
                    System.out.println("====================================");
                    System.out.println("  Admin user created successfully!  ");
                    System.out.println("  Username : admin                  ");
                    System.out.println("  Password : admin@1234             ");
                    System.out.println("====================================");
                } else {
                    System.out.println("[ERROR] Failed to create admin.");
                }
            }
        } catch (Exception ex) {
            System.out.println("[ERROR] Seeder failed: " + ex.getMessage());
        }
        System.exit(0);
    }
}
