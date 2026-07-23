package view;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Properties;
import javax.activation.DataHandler;
import javax.activation.FileDataSource;
import javax.imageio.ImageIO;
import javax.mail.*;
import javax.mail.internet.*;
import javax.swing.*;
import model.Ticket;

public class TicketPrintView extends JDialog {

    private static final String SMTP_HOST     = "smtp.gmail.com";
    private static final String SMTP_PORT     = "587";
    private static final String FROM_EMAIL    = "blaisingenzi@gmail.com";
    private static final String FROM_PASSWORD = "snegxucagupqgodx";

    private final Ticket ticket;
    private JPanel boardingPassPanel;

    public TicketPrintView(Frame owner, Ticket ticket) {
        super(owner, "Boarding Pass - " + ticket.getTicketNumber(), true);
        this.ticket = ticket;
        setSize(660, 380);
        setResizable(false);
        setLocationRelativeTo(owner);

        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(Color.WHITE);

        boardingPassPanel = buildBoardingPassPanel();

        // Bottom bar
        JPanel bottomBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 8));
        bottomBar.setBackground(new Color(245, 247, 252));
        bottomBar.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(200, 210, 230)));

        JButton sendBtn = new JButton("DOWNLOAD & SEND TO EMAIL");
        JButton closeBtn = new JButton("CLOSE");
        UITheme.stylePrimary(sendBtn);
        UITheme.styleDanger(closeBtn);
        sendBtn.addActionListener(e -> downloadAndSend());
        closeBtn.addActionListener(e -> dispose());
        bottomBar.add(closeBtn);
        bottomBar.add(sendBtn);

        content.add(boardingPassPanel, BorderLayout.CENTER);
        content.add(bottomBar, BorderLayout.SOUTH);
        setContentPane(content);
    }

    private JPanel buildBoardingPassPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        // Top bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(10, 25, 60));
        topBar.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 18, 12, 18));
        JLabel airline = new JLabel("AIRLINE TICKETING SYSTEM  -  BOARDING PASS");
        airline.setFont(new Font("Segoe UI", Font.BOLD, 15));
        airline.setForeground(new Color(212, 175, 55));
        JLabel statusLbl = new JLabel(ticket.getStatus() != null ? ticket.getStatus().toString() : "");
        statusLbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        statusLbl.setForeground(new Color(212, 175, 55));
        topBar.add(airline, BorderLayout.WEST);
        topBar.add(statusLbl, BorderLayout.EAST);

        // Body
        JPanel body = new JPanel(new GridLayout(1, 2, 0, 0));
        body.setBackground(Color.WHITE);
        body.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 18, 16, 18));

        String passengerName = ticket.getPassenger() != null ? ticket.getPassenger().getFullName() : "N/A";
        String passport      = ticket.getPassenger() != null ? ticket.getPassenger().getPassportNumber() : "N/A";
        String flightNo      = ticket.getBooking() != null && ticket.getBooking().getFlight() != null ? ticket.getBooking().getFlight().getFlightNumber() : "N/A";
        String route         = ticket.getBooking() != null && ticket.getBooking().getFlight() != null && ticket.getBooking().getFlight().getRoute() != null ? ticket.getBooking().getFlight().getRoute().toString() : "N/A";
        String dep           = ticket.getBooking() != null && ticket.getBooking().getFlight() != null && ticket.getBooking().getFlight().getDepartureTime() != null ? ticket.getBooking().getFlight().getDepartureTime().toString().replace("T", " ") : "N/A";
        String bookingRef    = ticket.getBooking() != null ? ticket.getBooking().getBookingReference() : "N/A";

        JPanel left = new JPanel(new GridLayout(0, 2, 8, 10));
        left.setBackground(Color.WHITE);
        addField(left, "Passenger", passengerName);
        addField(left, "Passport No", passport);
        addField(left, "Flight", flightNo);
        addField(left, "Route", route);
        addField(left, "Departure", dep);
        addField(left, "Booking Ref", bookingRef);

        JPanel right = new JPanel(new GridLayout(0, 2, 8, 10));
        right.setBackground(Color.WHITE);
        right.setBorder(javax.swing.BorderFactory.createCompoundBorder(
            javax.swing.BorderFactory.createMatteBorder(0, 1, 0, 0, new Color(200, 210, 230)),
            javax.swing.BorderFactory.createEmptyBorder(0, 14, 0, 0)));
        addField(right, "Ticket No",  ticket.getTicketNumber());
        addField(right, "Seat",       ticket.getSeatNumber() != null ? ticket.getSeatNumber() : "N/A");
        addField(right, "Class",      ticket.getTicketClass() != null ? ticket.getTicketClass().toString() : "N/A");
        addField(right, "Price",      String.format("USD %.2f", ticket.getPrice()));
        addField(right, "Issue Date", ticket.getIssueDate() != null ? ticket.getIssueDate().toString() : "N/A");
        addField(right, "Status",     ticket.getStatus() != null ? ticket.getStatus().toString() : "N/A");

        body.add(left);
        body.add(right);

        panel.add(topBar, BorderLayout.NORTH);
        panel.add(body, BorderLayout.CENTER);
        return panel;
    }

    private void addField(JPanel panel, String label, String value) {
        JLabel lbl = new JLabel(label + ":");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lbl.setForeground(new Color(100, 110, 140));
        JLabel val = new JLabel(value);
        val.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        val.setForeground(new Color(10, 25, 60));
        panel.add(lbl);
        panel.add(val);
    }

    private void downloadAndSend() {
        String toEmail = ticket.getPassenger() != null ? ticket.getPassenger().getEmail() : null;
        if (toEmail == null || toEmail.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Passenger has no email address on record.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JDialog progress = new JDialog(this, "Please Wait", false);
        JLabel msg = new JLabel("Sending boarding pass to " + toEmail + " ...", SwingConstants.CENTER);
        msg.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        msg.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        progress.add(msg);
        progress.pack();
        progress.setLocationRelativeTo(this);
        progress.setVisible(true);

        new Thread(() -> {
            try {
                int w = 660, h = 300;
                BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
                Graphics2D g2 = img.createGraphics();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                boardingPassPanel.setSize(w, h);
                boardingPassPanel.doLayout();
                boardingPassPanel.printAll(g2);
                g2.dispose();

                String fileName = "BoardingPass_" + ticket.getTicketNumber() + ".png";
                String downloadsPath = System.getProperty("user.home") + File.separator + "Downloads" + File.separator + fileName;
                File file = new File(downloadsPath);
                ImageIO.write(img, "png", file);

                sendEmail(toEmail, file, fileName);

                SwingUtilities.invokeLater(() -> {
                    progress.dispose();
                    JOptionPane.showMessageDialog(this,
                        "Boarding pass saved to Downloads and sent to:\n" + toEmail,
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                });

            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    progress.dispose();
                    JOptionPane.showMessageDialog(this, "Failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                });
            }
        }).start();
    }

    private void sendEmail(String toEmail, File attachment, String fileName) throws Exception {
        Properties props = new Properties();
        props.put("mail.smtp.auth",            "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host",            SMTP_HOST);
        props.put("mail.smtp.port",            SMTP_PORT);
        props.put("mail.smtp.ssl.trust",       "smtp.gmail.com");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM_EMAIL, FROM_PASSWORD);
            }
        });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(FROM_EMAIL, "Air Ticketing System"));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
        message.setSubject("Your Boarding Pass - " + ticket.getTicketNumber());

        MimeBodyPart textPart = new MimeBodyPart();
        textPart.setText(
            "Dear " + (ticket.getPassenger() != null ? ticket.getPassenger().getFullName() : "Passenger") + ",\n\n" +
            "Please find your boarding pass attached.\n\n" +
            "Ticket No   : " + ticket.getTicketNumber() + "\n" +
            "Booking Ref : " + (ticket.getBooking() != null ? ticket.getBooking().getBookingReference() : "N/A") + "\n" +
            "Seat        : " + (ticket.getSeatNumber() != null ? ticket.getSeatNumber() : "N/A") + "\n" +
            "Class       : " + (ticket.getTicketClass() != null ? ticket.getTicketClass() : "N/A") + "\n\n" +
            "Have a safe flight!\n\n" +
            "Regards,\nAir Ticketing Management System"
        );

        MimeBodyPart attachPart = new MimeBodyPart();
        attachPart.setDataHandler(new DataHandler(new FileDataSource(attachment)));
        attachPart.setFileName(fileName);

        Multipart multipart = new MimeMultipart();
        multipart.addBodyPart(textPart);
        multipart.addBodyPart(attachPart);
        message.setContent(multipart);

        Transport.send(message);
    }

    public static void show(Component parent, Ticket ticket) {
        Frame owner = parent instanceof Frame ? (Frame) parent : (Frame) SwingUtilities.getWindowAncestor(parent);
        new TicketPrintView(owner, ticket).setVisible(true);
    }
}
