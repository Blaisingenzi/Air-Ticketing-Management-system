package notification;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

public class EmailSender {

    private static final String SMTP_HOST     = "smtp.gmail.com";
    private static final String SMTP_PORT     = "587";
    private static final String FROM_EMAIL    = "blaisingenzi@gmail.com";
    private static final String FROM_PASSWORD = "snegxucagupqgodx";

    public static void sendOtp(String toEmail, String otp) {
        Properties props = new Properties();
        props.put("mail.smtp.auth",            "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host",            SMTP_HOST);
        props.put("mail.smtp.port",            SMTP_PORT);
        props.put("mail.smtp.ssl.trust",       "smtp.gmail.com");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM_EMAIL, FROM_PASSWORD);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(FROM_EMAIL, "Air Ticketing System"));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject("Air Ticketing System - OTP Verification Code");
            message.setText(
                "Dear User,\n\n" +
                "Your One-Time Password (OTP) for login verification is:\n\n" +
                "        " + otp + "\n\n" +
                "This OTP is valid for 5 minutes.\n" +
                "Do not share it with anyone.\n\n" +
                "If you did not request this, please contact the administrator.\n\n" +
                "Regards,\n" +
                "Air Ticketing Management System\n" +
                "Student ID: 27488"
            );
            Transport.send(message);
            System.out.println("[INFO] OTP email sent successfully to: " + toEmail);
        } catch (Exception ex) {
            System.err.println("[ERROR] Failed to send OTP email to " + toEmail + ": " + ex.getMessage());
        }
    }
}
