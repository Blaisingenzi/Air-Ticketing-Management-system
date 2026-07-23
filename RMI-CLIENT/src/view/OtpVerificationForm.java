package view;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import model.Passenger;
import service.PassengerService;

public class OtpVerificationForm extends javax.swing.JFrame {

    private final Passenger passenger;
    private javax.swing.JProgressBar progressBar;
    private javax.swing.JLabel loadingLabel;

    public OtpVerificationForm(Passenger passenger) {
        this.passenger = passenger;
        initComponents();
        setLocationRelativeTo(null);
        applyTheme();
        otpInfoLabel.setText("OTP sent to: " + passenger.getEmail());
        applyLanguage();
        // Show sending animation briefly
        showLoading(LanguageManager.get("otp.sending"));
        new javax.swing.Timer(2500, e -> {
            hideLoading();
            ((javax.swing.Timer) e.getSource()).stop();
        }).start();
    }

    private void applyLanguage() {
        titleLabel.setText(LanguageManager.get("otp.title"));
        subTitleLabel.setText(LanguageManager.get("otp.subtitle"));
        formTitleLabel.setText(LanguageManager.get("otp.formtitle"));
        otpLabel.setText(LanguageManager.get("otp.label"));
        verifyBtn.setText(LanguageManager.get("otp.verify"));
        backBtn.setText(LanguageManager.get("otp.back"));
        footerLabel.setText(LanguageManager.get("otp.footer"));
    }

    private void showLoading(String message) {
        loadingLabel.setText(message);
        loadingLabel.setVisible(true);
        progressBar.setVisible(true);
        verifyBtn.setEnabled(false);
        otpTxt.setEnabled(false);
        statusLabel.setText(message);
    }

    private void hideLoading() {
        loadingLabel.setVisible(false);
        progressBar.setVisible(false);
        verifyBtn.setEnabled(true);
        otpTxt.setEnabled(true);
        statusLabel.setText("Awaiting OTP entry");
    }

    private void applyTheme() {
        getContentPane().setBackground(UITheme.LIGHT_BG);
        headerPanel.setBackground(UITheme.NAVY);
        titleLabel.setFont(UITheme.FONT_TITLE);
        titleLabel.setForeground(UITheme.GOLD);
        subTitleLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 11));
        subTitleLabel.setForeground(new java.awt.Color(170, 185, 215));
        iconLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 36));
        iconLabel.setForeground(UITheme.GOLD);
        formCard.setBackground(UITheme.WHITE);
        formCard.setBorder(new EmptyBorder(25, 30, 25, 30));
        UITheme.styleLabel(formTitleLabel);
        formTitleLabel.setFont(UITheme.FONT_HEADER);
        formTitleLabel.setForeground(UITheme.NAVY);
        otpInfoLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        otpInfoLabel.setForeground(new java.awt.Color(60, 100, 180));
        UITheme.styleLabel(otpLabel);
        UITheme.styleField(otpTxt);
        UITheme.stylePrimary(verifyBtn);
        UITheme.styleDanger(backBtn);
        statusBar.setBackground(UITheme.NAVY);
        statusLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 11));
        statusLabel.setForeground(new java.awt.Color(170, 185, 215));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headerPanel = new javax.swing.JPanel();
        iconLabel = new javax.swing.JLabel();
        titleLabel = new javax.swing.JLabel();
        subTitleLabel = new javax.swing.JLabel();
        formCard = new javax.swing.JPanel();
        formTitleLabel = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        otpInfoLabel = new javax.swing.JLabel();
        otpLabel = new javax.swing.JLabel();
        otpTxt = new javax.swing.JTextField();
        btnPanel = new javax.swing.JPanel();
        verifyBtn = new javax.swing.JButton();
        backBtn = new javax.swing.JButton();
        footerLabel = new javax.swing.JLabel();
        statusBar = new javax.swing.JPanel();
        statusLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("OTP Verification");
        setResizable(false);

        headerPanel.setBackground(new java.awt.Color(10, 25, 60));

        iconLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
        iconLabel.setForeground(new java.awt.Color(212, 175, 55));
        iconLabel.setText("");

        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 20));
        titleLabel.setForeground(new java.awt.Color(212, 175, 55));
        titleLabel.setText("TWO-FACTOR AUTHENTICATION");

        subTitleLabel.setFont(new java.awt.Font("Segoe UI", 0, 11));
        subTitleLabel.setForeground(new java.awt.Color(170, 185, 215));
        subTitleLabel.setText("Enter the OTP sent to your registered email address");

        javax.swing.GroupLayout headerPanelLayout = new javax.swing.GroupLayout(headerPanel);
        headerPanel.setLayout(headerPanelLayout);
        headerPanelLayout.setHorizontalGroup(
            headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(headerPanelLayout.createSequentialGroup()
                .addGap(20).addComponent(iconLabel).addGap(14)
                .addGroup(headerPanelLayout.createParallelGroup()
                    .addComponent(titleLabel).addComponent(subTitleLabel))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        headerPanelLayout.setVerticalGroup(
            headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(headerPanelLayout.createSequentialGroup()
                .addGap(14)
                .addGroup(headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(iconLabel)
                    .addGroup(headerPanelLayout.createSequentialGroup()
                        .addComponent(titleLabel).addGap(4).addComponent(subTitleLabel)))
                .addGap(14))
        );

        formCard.setBackground(new java.awt.Color(255, 255, 255));

        // --- Loading indicator ---
        loadingLabel = new javax.swing.JLabel("Sending OTP to your email...");
        loadingLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.ITALIC, 12));
        loadingLabel.setForeground(new java.awt.Color(60, 100, 180));
        loadingLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        loadingLabel.setVisible(false);

        progressBar = new javax.swing.JProgressBar();
        progressBar.setIndeterminate(true);
        progressBar.setVisible(false);
        progressBar.setPreferredSize(new java.awt.Dimension(320, 8));
        progressBar.setForeground(new java.awt.Color(10, 25, 60));
        progressBar.setBorderPainted(false);

        formTitleLabel.setFont(new java.awt.Font("Segoe UI", 1, 14));
        formTitleLabel.setForeground(new java.awt.Color(10, 25, 60));
        formTitleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        formTitleLabel.setText("Enter Your One-Time Password");

        otpInfoLabel.setFont(new java.awt.Font("Segoe UI", 0, 12));
        otpInfoLabel.setForeground(new java.awt.Color(60, 100, 180));
        otpInfoLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        otpInfoLabel.setText("OTP sent to: ...");

        otpLabel.setFont(new java.awt.Font("Segoe UI", 0, 13));
        otpLabel.setText("OTP Code *");

        otpTxt.setFont(new java.awt.Font("Segoe UI", 0, 16));

        btnPanel.setOpaque(false);
        verifyBtn.setFont(new java.awt.Font("Segoe UI", 1, 12));
        verifyBtn.setText("VERIFY OTP");
        verifyBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                verifyBtnActionPerformed(evt);
            }
        });

        backBtn.setFont(new java.awt.Font("Segoe UI", 1, 12));
        backBtn.setText("BACK");
        backBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout btnPanelLayout = new javax.swing.GroupLayout(btnPanel);
        btnPanel.setLayout(btnPanelLayout);
        btnPanelLayout.setHorizontalGroup(
            btnPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnPanelLayout.createSequentialGroup()
                .addComponent(verifyBtn, 0, 150, Short.MAX_VALUE)
                .addGap(10)
                .addComponent(backBtn, 0, 150, Short.MAX_VALUE))
        );
        btnPanelLayout.setVerticalGroup(
            btnPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(verifyBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(backBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        footerLabel.setFont(new java.awt.Font("Segoe UI", 0, 11));
        footerLabel.setForeground(new java.awt.Color(130, 130, 150));
        footerLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        footerLabel.setText("OTP expires in 5 minutes. Do not share it with anyone.");

        javax.swing.GroupLayout formCardLayout = new javax.swing.GroupLayout(formCard);
        formCard.setLayout(formCardLayout);
        formCardLayout.setHorizontalGroup(
            formCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formCardLayout.createSequentialGroup()
                .addGap(30)
                .addGroup(formCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(formTitleLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE)
                    .addComponent(otpInfoLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE)
                    .addComponent(loadingLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE)
                    .addComponent(progressBar, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE)
                    .addComponent(otpLabel)
                    .addComponent(otpTxt, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE)
                    .addComponent(btnPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE)
                    .addComponent(footerLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE))
                .addGap(30))
        );
        formCardLayout.setVerticalGroup(
            formCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formCardLayout.createSequentialGroup()
                .addGap(20)
                .addComponent(formTitleLabel)
                .addGap(8)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 2, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(otpInfoLabel)
                .addGap(6)
                .addComponent(loadingLabel)
                .addGap(4)
                .addComponent(progressBar, javax.swing.GroupLayout.PREFERRED_SIZE, 8, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12)
                .addComponent(otpLabel)
                .addGap(6)
                .addComponent(otpTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20)
                .addComponent(btnPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14)
                .addComponent(footerLabel)
                .addGap(20))
        );

        statusBar.setBackground(new java.awt.Color(10, 25, 60));
        statusLabel.setFont(new java.awt.Font("Segoe UI", 0, 11));
        statusLabel.setForeground(new java.awt.Color(170, 185, 215));
        statusLabel.setText("Awaiting OTP entry");

        javax.swing.GroupLayout statusBarLayout = new javax.swing.GroupLayout(statusBar);
        statusBar.setLayout(statusBarLayout);
        statusBarLayout.setHorizontalGroup(
            statusBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(statusBarLayout.createSequentialGroup()
                .addGap(12).addComponent(statusLabel)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        statusBarLayout.setVerticalGroup(
            statusBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(statusBarLayout.createSequentialGroup()
                .addGap(5).addComponent(statusLabel).addGap(5))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(headerPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(40).addComponent(formCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(40, Short.MAX_VALUE))
            .addComponent(statusBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30)
                .addComponent(formCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30)
                .addComponent(statusBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void verifyBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_verifyBtnActionPerformed
        String otp = otpTxt.getText().trim();
        if (otp.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter the OTP code.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        showLoading(LanguageManager.get("otp.verifying"));
        new Thread(() -> {
            try {
                Registry registry = LocateRegistry.getRegistry("127.0.0.1", 5050);
                PassengerService service = (PassengerService) registry.lookup("passenger-service");
                boolean valid = service.verifyOtp(passenger.getId(), otp);
                javax.swing.SwingUtilities.invokeLater(() -> {
                    hideLoading();
                    if (valid) {
                        JOptionPane.showMessageDialog(this, "Login successful! Welcome, " + passenger.getFullName(), "Success", JOptionPane.INFORMATION_MESSAGE);
                        new DashboardForm(passenger).setVisible(true);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, "Invalid or expired OTP. Please try again.", "OTP Error", JOptionPane.ERROR_MESSAGE);
                        statusLabel.setText("OTP verification failed.");
                    }
                });
            } catch (Exception ex) {
                javax.swing.SwingUtilities.invokeLater(() -> {
                    hideLoading();
                    JOptionPane.showMessageDialog(this, "Server error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                });
            }
        }).start();
    }//GEN-LAST:event_verifyBtnActionPerformed

    private void backBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backBtnActionPerformed
        new LoginForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_backBtnActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backBtn;
    private javax.swing.JPanel btnPanel;
    private javax.swing.JLabel footerLabel;
    private javax.swing.JPanel formCard;
    private javax.swing.JLabel formTitleLabel;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel iconLabel;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel otpInfoLabel;
    private javax.swing.JLabel otpLabel;
    private javax.swing.JTextField otpTxt;
    private javax.swing.JPanel statusBar;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JLabel subTitleLabel;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JButton verifyBtn;
    // End of variables declaration//GEN-END:variables
}
