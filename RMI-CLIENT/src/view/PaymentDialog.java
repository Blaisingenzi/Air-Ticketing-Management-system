package view;

import java.awt.*;
import javax.swing.*;

public class PaymentDialog extends JDialog {

    private final double amount;
    private final String bookingRef;
    private boolean paymentSuccessful = false;

    private JTextField phoneTxt;
    private JTextField cardNumberTxt;
    private JTextField cardExpiryTxt;
    private JTextField cardCvvTxt;
    private JLabel statusLabel;
    private JButton payBtn;
    private JButton cancelBtn;
    private JProgressBar progressBar;
    private JTabbedPane tabs;

    public PaymentDialog(Frame owner, String bookingRef, double amount) {
        super(owner, "Payment - " + bookingRef, true);
        this.bookingRef = bookingRef;
        this.amount = amount;
        buildUI();
        pack();
        setResizable(false);
        setLocationRelativeTo(owner);
    }

    private void buildUI() {
        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBackground(Color.WHITE);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(10, 25, 60));
        header.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        JLabel title = new JLabel("Select Payment Method");
        title.setFont(new Font("Segoe UI", Font.BOLD, 14));
        title.setForeground(new Color(212, 175, 55));
        JLabel amountLbl = new JLabel(String.format("RWF %,.0f  (billed as EUR %.2f)", amount, amount / 1300.0));
        amountLbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        amountLbl.setForeground(new Color(212, 175, 55));
        header.add(title, BorderLayout.WEST);
        header.add(amountLbl, BorderLayout.EAST);

        // Booking ref info
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        infoPanel.setBackground(new Color(245, 247, 252));
        infoPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(200, 210, 230)));
        JLabel refLbl = new JLabel("Booking Reference: " + bookingRef);
        refLbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        refLbl.setForeground(new Color(10, 25, 60));
        infoPanel.add(refLbl);

        // Tabs for payment methods
        tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 12));
        tabs.addTab("  MTN MoMo  ", buildMomoTab());
        tabs.addTab("  Cash  ", buildCashTab());
        tabs.addTab("  Card  ", buildCardTab());

        // Status + progress
        statusLabel = new JLabel("Select a payment method and proceed.");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        statusLabel.setForeground(new Color(80, 100, 140));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 0));

        progressBar = new JProgressBar();
        progressBar.setIndeterminate(false);
        progressBar.setVisible(false);

        JPanel statusPanel = new JPanel(new BorderLayout(4, 4));
        statusPanel.setBackground(Color.WHITE);
        statusPanel.setBorder(BorderFactory.createEmptyBorder(4, 8, 0, 8));
        statusPanel.add(statusLabel, BorderLayout.CENTER);
        statusPanel.add(progressBar, BorderLayout.SOUTH);

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        btnPanel.setBackground(Color.WHITE);
        payBtn = new JButton("PAY NOW");
        cancelBtn = new JButton("CANCEL");
        UITheme.stylePrimary(payBtn);
        UITheme.styleDanger(cancelBtn);
        payBtn.addActionListener(e -> processPayment());
        cancelBtn.addActionListener(e -> dispose());
        btnPanel.add(cancelBtn);
        btnPanel.add(payBtn);

        JPanel center = new JPanel(new BorderLayout(6, 6));
        center.setBackground(Color.WHITE);
        center.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));
        center.add(infoPanel, BorderLayout.NORTH);
        center.add(tabs, BorderLayout.CENTER);
        center.add(statusPanel, BorderLayout.SOUTH);

        content.add(header, BorderLayout.NORTH);
        content.add(center, BorderLayout.CENTER);
        content.add(btnPanel, BorderLayout.SOUTH);
        setContentPane(content);
        setSize(460, 380);
    }

    // ── MoMo Tab ─────────────────────────────────────────────────────────────
    private JPanel buildMomoTab() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 4, 6, 4);
        g.anchor = GridBagConstraints.WEST;

        JLabel icon = new JLabel("MTN Mobile Money");
        icon.setFont(new Font("Segoe UI", Font.BOLD, 13));
        icon.setForeground(new Color(255, 204, 0));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        p.add(icon, g);

        g.gridwidth = 1; g.gridy = 1;
        g.gridx = 0; p.add(new JLabel("Phone Number (MSISDN):"), g);
        g.gridx = 1;
        phoneTxt = new JTextField("46733123450", 18);
        phoneTxt.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        UITheme.styleField(phoneTxt);
        p.add(phoneTxt, g);

        g.gridy = 2; g.gridx = 0; g.gridwidth = 2;
        JLabel hint = new JLabel("Sandbox test number: 46733123450");
        hint.setFont(new Font("Segoe UI", Font.ITALIC, 10));
        hint.setForeground(Color.GRAY);
        p.add(hint, g);

        return p;
    }

    // ── Cash Tab ─────────────────────────────────────────────────────────────
    private JPanel buildCashTab() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 4, 8, 4);
        g.anchor = GridBagConstraints.WEST;

        JLabel title = new JLabel("Cash Payment");
        title.setFont(new Font("Segoe UI", Font.BOLD, 13));
        title.setForeground(new Color(10, 25, 60));
        g.gridx = 0; g.gridy = 0; p.add(title, g);

        g.gridy = 1;
        JLabel amtLbl = new JLabel(String.format("Amount Due:  RWF %,.0f", amount));
        amtLbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        p.add(amtLbl, g);

        g.gridy = 2;
        JLabel inst = new JLabel("<html>Please pay the amount at the counter.<br>Click PAY NOW to confirm cash received.</html>");
        inst.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        inst.setForeground(new Color(80, 100, 140));
        p.add(inst, g);

        return p;
    }

    // ── Card Tab ─────────────────────────────────────────────────────────────
    private JPanel buildCardTab() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 4, 5, 4);
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Credit / Debit Card");
        title.setFont(new Font("Segoe UI", Font.BOLD, 13));
        title.setForeground(new Color(10, 25, 60));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2; p.add(title, g);

        g.gridwidth = 1;
        g.gridy = 1; g.gridx = 0; p.add(new JLabel("Card Number:"), g);
        g.gridx = 1;
        cardNumberTxt = new JTextField("4111111111111111", 18);
        cardNumberTxt.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        UITheme.styleField(cardNumberTxt);
        p.add(cardNumberTxt, g);

        g.gridy = 2; g.gridx = 0; p.add(new JLabel("Expiry (MM/YY):"), g);
        g.gridx = 1;
        cardExpiryTxt = new JTextField("12/26", 8);
        cardExpiryTxt.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        UITheme.styleField(cardExpiryTxt);
        p.add(cardExpiryTxt, g);

        g.gridy = 3; g.gridx = 0; p.add(new JLabel("CVV:"), g);
        g.gridx = 1;
        cardCvvTxt = new JPasswordField("123", 5);
        cardCvvTxt.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        UITheme.styleField(cardCvvTxt);
        p.add(cardCvvTxt, g);

        g.gridy = 4; g.gridx = 0; g.gridwidth = 2;
        JLabel hint = new JLabel("Sandbox test card: 4111111111111111");
        hint.setFont(new Font("Segoe UI", Font.ITALIC, 10));
        hint.setForeground(Color.GRAY);
        p.add(hint, g);

        return p;
    }

    // ── Payment Processing ────────────────────────────────────────────────────
    private void processPayment() {
        int selectedTab = tabs.getSelectedIndex();

        if (selectedTab == 0) processMomoPayment();
        else if (selectedTab == 1) processCashPayment();
        else processCardPayment();
    }

    private void processMomoPayment() {
        String phone = phoneTxt.getText().trim();
        if (phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a phone number.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        setProcessing(true, "Provisioning API user...");

        new Thread(() -> {
            try {
                String apiUserId = MomoConfig.newUUID();
                MomoService.createApiUser(apiUserId);
                updateStatus("Getting API key...");
                String apiKey = MomoService.createApiKey(apiUserId);
                updateStatus("Getting access token...");
                String token = MomoService.getAccessToken(apiUserId, apiKey);
                String paymentRef = MomoConfig.newUUID();
                updateStatus("Sending MoMo request to " + phone + "...");
                double eurAmount = Math.max(1.0, amount / 1300.0); // convert RWF to EUR for sandbox
                MomoService.requestToPay(token, paymentRef, phone, eurAmount);
                updateStatus("Waiting for confirmation...");
                String status = "PENDING";
                for (int i = 0; i < 10; i++) {
                    Thread.sleep(3000);
                    status = MomoService.getPaymentStatus(token, paymentRef);
                    updateStatus("Status: " + status);
                    if (!status.equals("PENDING")) break;
                }
                final String fs = status;
                SwingUtilities.invokeLater(() -> {
                    setProcessing(false, "");
                    if (fs.equals("SUCCESSFUL")) {
                        paymentSuccessful = true;
                        JOptionPane.showMessageDialog(this,
                            "MoMo Payment SUCCESSFUL!\nAmount: RWF " + String.format("%,.0f", amount),
                            "Payment Success", JOptionPane.INFORMATION_MESSAGE);
                        dispose();
                    } else {
                        statusLabel.setForeground(Color.RED);
                        statusLabel.setText("Payment " + fs + ". Please try again.");
                    }
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    setProcessing(false, "");
                    statusLabel.setForeground(Color.RED);
                    statusLabel.setText("Error: " + ex.getMessage());
                });
            }
        }).start();
    }

    private void processCashPayment() {
        int confirm = JOptionPane.showConfirmDialog(this,
            String.format("Confirm cash payment of RWF %,.0f received?", amount),
            "Confirm Cash Payment", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            paymentSuccessful = true;
            JOptionPane.showMessageDialog(this,
                String.format("Cash payment of RWF %,.0f confirmed!", amount),
                "Payment Success", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        }
    }

    private void processCardPayment() {
        String card = cardNumberTxt.getText().trim();
        String expiry = cardExpiryTxt.getText().trim();
        String cvv = new String(((JPasswordField) cardCvvTxt).getPassword()).trim();
        if (card.isEmpty() || expiry.isEmpty() || cvv.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all card details.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        setProcessing(true, "Processing card payment...");
        new Thread(() -> {
            try {
                Thread.sleep(2000); // simulate processing
                SwingUtilities.invokeLater(() -> {
                    setProcessing(false, "");
                    paymentSuccessful = true;
                    JOptionPane.showMessageDialog(this,
                        String.format("Card payment of RWF %,.0f successful!", amount),
                        "Payment Success", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> setProcessing(false, "Error: " + ex.getMessage()));
            }
        }).start();
    }

    private void setProcessing(boolean processing, String msg) {
        payBtn.setEnabled(!processing);
        cancelBtn.setEnabled(!processing);
        progressBar.setIndeterminate(processing);
        progressBar.setVisible(processing);
        statusLabel.setForeground(new Color(80, 100, 140));
        statusLabel.setText(msg);
    }

    private void updateStatus(String msg) {
        SwingUtilities.invokeLater(() -> {
            statusLabel.setForeground(new Color(80, 100, 140));
            statusLabel.setText(msg);
        });
    }

    public boolean isPaymentSuccessful() { return paymentSuccessful; }

    public static boolean show(Component parent, String bookingRef, double amount) {
        Frame owner = parent instanceof Frame ? (Frame) parent : (Frame) SwingUtilities.getWindowAncestor(parent);
        PaymentDialog d = new PaymentDialog(owner, bookingRef, amount);
        d.setVisible(true);
        return d.paymentSuccessful;
    }
}
