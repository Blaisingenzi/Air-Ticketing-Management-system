package view;

import javax.swing.*;
import model.ERole;
import model.Passenger;

public class DashboardForm extends javax.swing.JFrame {

    private final Passenger currentUser;

    public DashboardForm(Passenger currentUser) {
        this.currentUser = currentUser;
        initComponents();
        setLocationRelativeTo(null);
        applyTheme();
        welcomeLabel.setText("Welcome back,  " + currentUser.getFullName());
        roleLabel.setText("Role: " + currentUser.getRole() + "   |   " + currentUser.getEmail());
        applyRolePermissions();
        applyLanguage();
    }

    private void applyLanguage() {
        titleLabel.setText(LanguageManager.get("dash.title"));
        subTitleLabel.setText(LanguageManager.get("dash.subtitle"));
        flightBtn.setText(LanguageManager.get("dash.flight"));
        passengerBtn.setText(LanguageManager.get("dash.passenger"));
        bookingBtn.setText(LanguageManager.get("dash.booking"));
        ticketBtn.setText(LanguageManager.get("dash.ticket"));
        routeBtn.setText(LanguageManager.get("dash.route"));
        reportBtn.setText(LanguageManager.get("dash.report"));
        userMgtBtn.setText(LanguageManager.get("dash.usermgt"));
        logoutBtn.setText(LanguageManager.get("dash.logout"));
    }

    private void applyRolePermissions() {
        ERole role = currentUser.getRole();
        // PASSENGER: can only view bookings and tickets
        if (role == ERole.PASSENGER) {
            flightBtn.setEnabled(false);
            passengerBtn.setEnabled(false);
            routeBtn.setEnabled(false);
            reportBtn.setEnabled(false);
            userMgtBtn.setEnabled(false);
        }
        // AGENT: can manage flights, bookings, tickets, passengers but not routes, users, reports
        if (role == ERole.AGENT) {
            routeBtn.setEnabled(false);
            userMgtBtn.setEnabled(false);
        }
        // ADMIN: full access - all buttons enabled
    }

    private void applyTheme() {
        getContentPane().setBackground(UITheme.LIGHT_BG);
        headerPanel.setBackground(UITheme.NAVY);
        titleLabel.setFont(UITheme.FONT_TITLE);
        titleLabel.setForeground(UITheme.GOLD);
        subTitleLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 11));
        subTitleLabel.setForeground(new java.awt.Color(170, 185, 215));
        iconLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 28));
        iconLabel.setForeground(UITheme.GOLD);
        welcomePanel.setBackground(new java.awt.Color(230, 235, 248));
        welcomePanel.setBorder(javax.swing.BorderFactory.createCompoundBorder(
            new javax.swing.border.LineBorder(UITheme.BORDER_CLR, 1, true),
            new javax.swing.border.EmptyBorder(12, 18, 12, 18)));
        welcomeLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15));
        welcomeLabel.setForeground(UITheme.NAVY);
        roleLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        roleLabel.setForeground(new java.awt.Color(80, 100, 140));
        UITheme.stylePrimary(flightBtn);
        UITheme.stylePrimary(passengerBtn);
        UITheme.stylePrimary(bookingBtn);
        UITheme.stylePrimary(ticketBtn);
        UITheme.stylePrimary(routeBtn);
        UITheme.stylePrimary(reportBtn);
        UITheme.stylePrimary(userMgtBtn);
        UITheme.styleDanger(logoutBtn);
        statusBar.setBackground(UITheme.NAVY);
        statusLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 11));
        statusLabel.setForeground(new java.awt.Color(170, 185, 215));
        copyrightLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 11));
        copyrightLabel.setForeground(new java.awt.Color(130, 145, 175));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headerPanel = new javax.swing.JPanel();
        iconLabel = new javax.swing.JLabel();
        titleLabel = new javax.swing.JLabel();
        subTitleLabel = new javax.swing.JLabel();
        welcomePanel = new javax.swing.JPanel();
        welcomeLabel = new javax.swing.JLabel();
        roleLabel = new javax.swing.JLabel();
        menuPanel = new javax.swing.JPanel();
        flightBtn = new javax.swing.JButton();
        passengerBtn = new javax.swing.JButton();
        bookingBtn = new javax.swing.JButton();
        ticketBtn = new javax.swing.JButton();
        routeBtn = new javax.swing.JButton();
        reportBtn = new javax.swing.JButton();
        userMgtBtn = new javax.swing.JButton();
        logoutBtn = new javax.swing.JButton();
        statusBar = new javax.swing.JPanel();
        statusLabel = new javax.swing.JLabel();
        copyrightLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Air Ticketing Management System - Dashboard");
        setMinimumSize(new java.awt.Dimension(480, 650));

        headerPanel.setBackground(new java.awt.Color(10, 25, 60));
        iconLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 28));
        iconLabel.setForeground(new java.awt.Color(212, 175, 55));
        iconLabel.setText("");
        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 22));
        titleLabel.setForeground(new java.awt.Color(212, 175, 55));
        titleLabel.setText("AIRLINE TICKETING SYSTEM");
        subTitleLabel.setFont(new java.awt.Font("Segoe UI", 0, 11));
        subTitleLabel.setForeground(new java.awt.Color(170, 185, 215));
        subTitleLabel.setText("Distributed Management Platform  |  INGENZI DEVS");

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

        welcomePanel.setBackground(new java.awt.Color(230, 235, 248));
        welcomeLabel.setFont(new java.awt.Font("Segoe UI", 1, 15));
        welcomeLabel.setForeground(new java.awt.Color(10, 25, 60));
        welcomeLabel.setText("Welcome back, User");
        roleLabel.setFont(new java.awt.Font("Segoe UI", 0, 12));
        roleLabel.setForeground(new java.awt.Color(80, 100, 140));
        roleLabel.setText("Role: ADMIN");

        javax.swing.GroupLayout welcomePanelLayout = new javax.swing.GroupLayout(welcomePanel);
        welcomePanel.setLayout(welcomePanelLayout);
        welcomePanelLayout.setHorizontalGroup(
            welcomePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(welcomePanelLayout.createSequentialGroup()
                .addGap(18).addGroup(welcomePanelLayout.createParallelGroup()
                    .addComponent(welcomeLabel).addComponent(roleLabel))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        welcomePanelLayout.setVerticalGroup(
            welcomePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(welcomePanelLayout.createSequentialGroup()
                .addGap(12).addComponent(welcomeLabel).addGap(4).addComponent(roleLabel).addGap(12))
        );

        menuPanel.setOpaque(false);

        flightBtn.setFont(new java.awt.Font("Segoe UI", 1, 13));
        flightBtn.setText("  Flight Management");
        flightBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        flightBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { flightBtnActionPerformed(evt); }
        });

        passengerBtn.setFont(new java.awt.Font("Segoe UI", 1, 13));
        passengerBtn.setText("  Passenger Management");
        passengerBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        passengerBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { passengerBtnActionPerformed(evt); }
        });

        bookingBtn.setFont(new java.awt.Font("Segoe UI", 1, 13));
        bookingBtn.setText("  Booking Management");
        bookingBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        bookingBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { bookingBtnActionPerformed(evt); }
        });

        ticketBtn.setFont(new java.awt.Font("Segoe UI", 1, 13));
        ticketBtn.setText("  Ticket Management");
        ticketBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ticketBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { ticketBtnActionPerformed(evt); }
        });

        routeBtn.setFont(new java.awt.Font("Segoe UI", 1, 13));
        routeBtn.setText("  Route Management");
        routeBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        routeBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { routeBtnActionPerformed(evt); }
        });

        reportBtn.setFont(new java.awt.Font("Segoe UI", 1, 13));
        reportBtn.setText("  Reports and Export");
        reportBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        reportBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { reportBtnActionPerformed(evt); }
        });

        userMgtBtn.setFont(new java.awt.Font("Segoe UI", 1, 13));
        userMgtBtn.setText("  User Management  [ADMIN ONLY]");
        userMgtBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        userMgtBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { userMgtBtnActionPerformed(evt); }
        });

        logoutBtn.setFont(new java.awt.Font("Segoe UI", 1, 13));
        logoutBtn.setText("  Logout");
        logoutBtn.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        logoutBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { logoutBtnActionPerformed(evt); }
        });

        javax.swing.GroupLayout menuPanelLayout = new javax.swing.GroupLayout(menuPanel);
        menuPanel.setLayout(menuPanelLayout);
        menuPanelLayout.setHorizontalGroup(
            menuPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(flightBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
            .addComponent(passengerBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
            .addComponent(bookingBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
            .addComponent(ticketBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
            .addComponent(routeBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
            .addComponent(reportBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
            .addComponent(userMgtBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
            .addComponent(logoutBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
        );
        menuPanelLayout.setVerticalGroup(
            menuPanelLayout.createSequentialGroup()
            .addComponent(flightBtn, 44, 44, 44).addGap(8)
            .addComponent(passengerBtn, 44, 44, 44).addGap(8)
            .addComponent(bookingBtn, 44, 44, 44).addGap(8)
            .addComponent(ticketBtn, 44, 44, 44).addGap(8)
            .addComponent(routeBtn, 44, 44, 44).addGap(8)
            .addComponent(reportBtn, 44, 44, 44).addGap(8)
            .addComponent(userMgtBtn, 44, 44, 44).addGap(16)
            .addComponent(logoutBtn, 44, 44, 44)
        );

        statusBar.setBackground(new java.awt.Color(10, 25, 60));
        statusLabel.setFont(new java.awt.Font("Segoe UI", 0, 11));
        statusLabel.setForeground(new java.awt.Color(170, 185, 215));
        statusLabel.setText("Dashboard");
        copyrightLabel.setFont(new java.awt.Font("Segoe UI", 0, 11));
        copyrightLabel.setForeground(new java.awt.Color(130, 145, 175));
        copyrightLabel.setText("Air Ticketing Management System  2025  |  INGENZI DEVS");

        javax.swing.GroupLayout statusBarLayout = new javax.swing.GroupLayout(statusBar);
        statusBar.setLayout(statusBarLayout);
        statusBarLayout.setHorizontalGroup(
            statusBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(statusBarLayout.createSequentialGroup()
                .addGap(12).addComponent(statusLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(copyrightLabel).addGap(12))
        );
        statusBarLayout.setVerticalGroup(
            statusBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(statusBarLayout.createSequentialGroup()
                .addGap(5)
                .addGroup(statusBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(statusLabel).addComponent(copyrightLabel))
                .addGap(5))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(headerPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(40).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(welcomePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(menuPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(40))
            .addComponent(statusBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20).addComponent(welcomePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20).addComponent(menuPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20).addComponent(statusBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void flightBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_flightBtnActionPerformed
        new FlightModule(currentUser).setVisible(true);
    }//GEN-LAST:event_flightBtnActionPerformed

    private void passengerBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passengerBtnActionPerformed
        new PassengerModule(currentUser).setVisible(true);
    }//GEN-LAST:event_passengerBtnActionPerformed

    private void bookingBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bookingBtnActionPerformed
        new BookingModule(currentUser).setVisible(true);
    }//GEN-LAST:event_bookingBtnActionPerformed

    private void ticketBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ticketBtnActionPerformed
        new TicketModule(currentUser).setVisible(true);
    }//GEN-LAST:event_ticketBtnActionPerformed

    private void routeBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_routeBtnActionPerformed
        new RouteModule(currentUser).setVisible(true);
    }//GEN-LAST:event_routeBtnActionPerformed

    private void reportBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reportBtnActionPerformed
        new ReportModule(currentUser).setVisible(true);
    }//GEN-LAST:event_reportBtnActionPerformed

    private void userMgtBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_userMgtBtnActionPerformed
        new UserManagementModule(currentUser).setVisible(true);
    }//GEN-LAST:event_userMgtBtnActionPerformed

    private void logoutBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutBtnActionPerformed
        int c = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Confirm Logout", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (c == JOptionPane.YES_OPTION) { new LoginForm().setVisible(true); this.dispose(); }
    }//GEN-LAST:event_logoutBtnActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bookingBtn;
    private javax.swing.JLabel copyrightLabel;
    private javax.swing.JButton flightBtn;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel iconLabel;
    private javax.swing.JButton logoutBtn;
    private javax.swing.JPanel menuPanel;
    private javax.swing.JButton passengerBtn;
    private javax.swing.JButton reportBtn;
    private javax.swing.JLabel roleLabel;
    private javax.swing.JButton routeBtn;
    private javax.swing.JPanel statusBar;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JLabel subTitleLabel;
    private javax.swing.JButton ticketBtn;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JButton userMgtBtn;
    private javax.swing.JLabel welcomeLabel;
    private javax.swing.JPanel welcomePanel;
    // End of variables declaration//GEN-END:variables
}
