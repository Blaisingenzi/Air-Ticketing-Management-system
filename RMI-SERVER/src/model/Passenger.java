package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;

@Entity
@Table(name = "passenger")
public class Passenger implements Serializable {

    private static final long serialVersionUID = 100L;

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private int id;
    @Column(name = "full_name") private String fullName;
    @Column(name = "date_of_birth") private LocalDate dateOfBirth;
    private String nationality;
    @Column(name = "passport_number", unique = true) private String passportNumber;
    @Column(unique = true) private String email;
    @Column(name = "phone_number") private String phoneNumber;
    @Column(unique = true) private String username;
    @Column(name = "password_hash") private String passwordHash;
    @Enumerated(EnumType.STRING) private ERole role;
    @Column(name = "otp_code") private String otpCode;
    @Column(name = "otp_expiry") private LocalDate otpExpiry;
    @Column(name = "account_locked") private boolean accountLocked;
    @Column(name = "failed_otp_attempts") private int failedOtpAttempts;

    // LAZY - do not load tickets/bookings unless explicitly needed
    @OneToMany(mappedBy = "passenger", fetch = FetchType.LAZY)
    private List<Ticket> tickets = new ArrayList<>();

    @ManyToMany(mappedBy = "passengers", fetch = FetchType.LAZY)
    private List<Booking> bookings = new ArrayList<>();

    public Passenger() {}
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }
    public String getPassportNumber() { return passportNumber; }
    public void setPassportNumber(String passportNumber) { this.passportNumber = passportNumber; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public ERole getRole() { return role; }
    public void setRole(ERole role) { this.role = role; }
    public String getOtpCode() { return otpCode; }
    public void setOtpCode(String otpCode) { this.otpCode = otpCode; }
    public LocalDate getOtpExpiry() { return otpExpiry; }
    public void setOtpExpiry(LocalDate otpExpiry) { this.otpExpiry = otpExpiry; }
    public boolean isAccountLocked() { return accountLocked; }
    public void setAccountLocked(boolean accountLocked) { this.accountLocked = accountLocked; }
    public int getFailedOtpAttempts() { return failedOtpAttempts; }
    public void setFailedOtpAttempts(int failedOtpAttempts) { this.failedOtpAttempts = failedOtpAttempts; }
    public List<Ticket> getTickets() { return tickets; }
    public void setTickets(List<Ticket> tickets) { this.tickets = tickets; }
    public List<Booking> getBookings() { return bookings; }
    public void setBookings(List<Booking> bookings) { this.bookings = bookings; }
    @Override public String toString() { return fullName + " (" + passportNumber + ")"; }
}
