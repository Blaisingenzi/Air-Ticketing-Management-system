package view;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.*;
import service.*;

public class UserManagementModule extends javax.swing.JFrame {

    private final Passenger currentUser;
    private DefaultTableModel tableModel;
    private List<Passenger> userList;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\+?[0-9]{7,15}$");
    private static final Pattern NAME_PATTERN  = Pattern.compile("^[A-Za-z\\-' ]+$");

    public UserManagementModule(Passenger currentUser) {
        this.currentUser = currentUser;
        initComponents();
        setLocationRelativeTo(null);
        applyTheme();
        loadRoleCombo();
        loadTable();
    }

    private void applyTheme() {
        getContentPane().setBackground(UITheme.LIGHT_BG);
        headerPanel.setBackground(UITheme.NAVY);
        titleLabel.setFont(UITheme.FONT_TITLE); titleLabel.setForeground(UITheme.GOLD);
        subTitleLabel.setFont(new java.awt.Font("Segoe UI", 0, 11)); subTitleLabel.setForeground(new java.awt.Color(170, 185, 215));
        iconLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24)); iconLabel.setForeground(UITheme.GOLD);
        formCard.setBackground(UITheme.WHITE); tableCard.setBackground(UITheme.WHITE);
        UITheme.styleLabel(nameLabel); UITheme.styleLabel(dobLabel); UITheme.styleLabel(nationalityLabel);
        UITheme.styleLabel(passportLabel); UITheme.styleLabel(emailLabel); UITheme.styleLabel(phoneLabel);
        UITheme.styleLabel(usernameLabel); UITheme.styleLabel(passwordLabel); UITheme.styleLabel(roleLabel2);
        UITheme.styleLabel(searchLabel);
        UITheme.styleField(nameTxt); UITheme.styleField(dobTxt); UITheme.styleField(nationalityTxt);
        UITheme.styleField(passportTxt); UITheme.styleField(emailTxt); UITheme.styleField(phoneTxt);
        UITheme.styleField(usernameTxt); UITheme.styleField(passwordTxt); UITheme.styleField(searchTxt);
        UITheme.styleCombo(roleCombo);
        UITheme.stylePrimary(saveBtn); UITheme.stylePrimary(updateBtn);
        UITheme.styleDanger(deleteBtn); UITheme.stylePrimary(clearBtn);
        UITheme.stylePrimary(searchBtn); UITheme.stylePrimary(backBtn);
        UITheme.styleTable(userTable);
        statusBar.setBackground(UITheme.NAVY);
        statusLabel.setFont(new java.awt.Font("Segoe UI", 0, 11)); statusLabel.setForeground(new java.awt.Color(170, 185, 215));
    }

    private void loadRoleCombo() {
        roleCombo.removeAllItems();
        for (ERole r : ERole.values()) roleCombo.addItem(r);
    }

    private void loadTable() {
        try {
            tableModel.setRowCount(0);
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            PassengerService ps = (PassengerService) r.lookup("passenger-service");
            userList = ps.findAllPassengers();
            for (Passenger p : userList) {
                tableModel.addRow(new Object[]{
                    p.getId(), p.getFullName(), p.getUsername(), p.getRole(),
                    p.getEmail(), p.getPhoneNumber(), p.isAccountLocked() ? "LOCKED" : "ACTIVE"
                });
            }
            statusLabel.setText("Loaded " + userList.size() + " users.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Failed to load users: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean validateInputs(boolean isNew) {
        String name = nameTxt.getText().trim();
        if (name.isEmpty()) { JOptionPane.showMessageDialog(this, "Full name is required.", "Validation", JOptionPane.WARNING_MESSAGE); return false; }
        if (!NAME_PATTERN.matcher(name).matches()) { JOptionPane.showMessageDialog(this, "Name must contain only letters, hyphens or apostrophes.", "Validation", JOptionPane.WARNING_MESSAGE); return false; }
        try {
            LocalDate dob = LocalDate.parse(dobTxt.getText().trim(), FMT);
            if (dob.isAfter(LocalDate.now().minusYears(2))) { JOptionPane.showMessageDialog(this, "User must be at least 2 years old.", "Validation", JOptionPane.WARNING_MESSAGE); return false; }
        } catch (DateTimeParseException e) { JOptionPane.showMessageDialog(this, "Date of birth must be DD/MM/YYYY.", "Validation", JOptionPane.WARNING_MESSAGE); return false; }
        if (passportTxt.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(this, "Passport number is required.", "Validation", JOptionPane.WARNING_MESSAGE); return false; }
        if (!EMAIL_PATTERN.matcher(emailTxt.getText().trim()).matches()) { JOptionPane.showMessageDialog(this, "Invalid email address.", "Validation", JOptionPane.WARNING_MESSAGE); return false; }
        String phone = phoneTxt.getText().trim();
        if (!phone.isEmpty() && !PHONE_PATTERN.matcher(phone).matches()) { JOptionPane.showMessageDialog(this, "Phone must be 7-15 digits with optional + prefix.", "Validation", JOptionPane.WARNING_MESSAGE); return false; }
        if (usernameTxt.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(this, "Username is required.", "Validation", JOptionPane.WARNING_MESSAGE); return false; }
        if (isNew && passwordTxt.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(this, "Password is required.", "Validation", JOptionPane.WARNING_MESSAGE); return false; }
        return true;
    }

    private void clearForm() {
        nameTxt.setText(""); dobTxt.setText(""); nationalityTxt.setText(""); passportTxt.setText("");
        emailTxt.setText(""); phoneTxt.setText(""); usernameTxt.setText(""); passwordTxt.setText(""); searchTxt.setText("");
        if (roleCombo.getItemCount() > 0) roleCombo.setSelectedIndex(0);
        userTable.clearSelection();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{"ID", "Full Name", "Username", "Role", "Email", "Phone", "Status"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        headerPanel = new javax.swing.JPanel();
        iconLabel = new javax.swing.JLabel();
        titleLabel = new javax.swing.JLabel();
        subTitleLabel = new javax.swing.JLabel();
        formCard = new javax.swing.JPanel();
        nameLabel = new javax.swing.JLabel();
        nameTxt = new javax.swing.JTextField();
        dobLabel = new javax.swing.JLabel();
        dobTxt = new javax.swing.JTextField();
        nationalityLabel = new javax.swing.JLabel();
        nationalityTxt = new javax.swing.JTextField();
        passportLabel = new javax.swing.JLabel();
        passportTxt = new javax.swing.JTextField();
        emailLabel = new javax.swing.JLabel();
        emailTxt = new javax.swing.JTextField();
        phoneLabel = new javax.swing.JLabel();
        phoneTxt = new javax.swing.JTextField();
        usernameLabel = new javax.swing.JLabel();
        usernameTxt = new javax.swing.JTextField();
        passwordLabel = new javax.swing.JLabel();
        passwordTxt = new javax.swing.JTextField();
        roleLabel2 = new javax.swing.JLabel();
        roleCombo = new javax.swing.JComboBox<>();
        btnPanel = new javax.swing.JPanel();
        saveBtn = new javax.swing.JButton();
        updateBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();
        clearBtn = new javax.swing.JButton();
        tableCard = new javax.swing.JPanel();
        searchLabel = new javax.swing.JLabel();
        searchTxt = new javax.swing.JTextField();
        searchBtn = new javax.swing.JButton();
        backBtn = new javax.swing.JButton();
        tableScrollPane = new javax.swing.JScrollPane();
        userTable = new javax.swing.JTable();
        statusBar = new javax.swing.JPanel();
        statusLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("User Management - Admin Only");

        headerPanel.setBackground(new java.awt.Color(10, 25, 60));
        iconLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
        iconLabel.setForeground(new java.awt.Color(212, 175, 55));
        iconLabel.setText("[USR]");
        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 20));
        titleLabel.setForeground(new java.awt.Color(212, 175, 55));
        titleLabel.setText("USER MANAGEMENT");
        subTitleLabel.setFont(new java.awt.Font("Segoe UI", 0, 11));
        subTitleLabel.setForeground(new java.awt.Color(170, 185, 215));
        subTitleLabel.setText("Create and manage Admin, Agent and Passenger accounts");

        javax.swing.GroupLayout hpl = new javax.swing.GroupLayout(headerPanel); headerPanel.setLayout(hpl);
        hpl.setHorizontalGroup(hpl.createSequentialGroup().addGap(20).addComponent(iconLabel).addGap(12).addGroup(hpl.createParallelGroup().addComponent(titleLabel).addComponent(subTitleLabel)).addContainerGap(Short.MAX_VALUE, Short.MAX_VALUE));
        hpl.setVerticalGroup(hpl.createSequentialGroup().addGap(12).addGroup(hpl.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(iconLabel).addGroup(hpl.createSequentialGroup().addComponent(titleLabel).addGap(3).addComponent(subTitleLabel))).addGap(12));

        formCard.setBackground(java.awt.Color.WHITE);
        formCard.setBorder(javax.swing.BorderFactory.createTitledBorder(
            javax.swing.BorderFactory.createLineBorder(new java.awt.Color(10, 25, 60), 1, true),
            " User Account Details ", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP,
            new java.awt.Font("Segoe UI", 1, 12), new java.awt.Color(10, 25, 60)));

        nameLabel.setText("Full Name *");
        dobLabel.setText("Date of Birth (DD/MM/YYYY) *");
        nationalityLabel.setText("Nationality");
        passportLabel.setText("Passport Number *");
        emailLabel.setText("Email Address *");
        phoneLabel.setText("Phone Number");
        usernameLabel.setText("Username *");
        passwordLabel.setText("Password *");
        roleLabel2.setText("Role *");

        javax.swing.GroupLayout fcl = new javax.swing.GroupLayout(formCard); formCard.setLayout(fcl);
        fcl.setHorizontalGroup(fcl.createSequentialGroup().addGap(15)
            .addGroup(fcl.createParallelGroup()
                .addComponent(nameLabel).addComponent(nameTxt, 200, 200, 200)
                .addComponent(passportLabel).addComponent(passportTxt, 200, 200, 200)
                .addComponent(emailLabel).addComponent(emailTxt, 200, 200, 200)
                .addComponent(usernameLabel).addComponent(usernameTxt, 200, 200, 200)
                .addComponent(roleLabel2).addComponent(roleCombo, 200, 200, 200))
            .addGap(20)
            .addGroup(fcl.createParallelGroup()
                .addComponent(dobLabel).addComponent(dobTxt, 200, 200, 200)
                .addComponent(nationalityLabel).addComponent(nationalityTxt, 200, 200, 200)
                .addComponent(phoneLabel).addComponent(phoneTxt, 200, 200, 200)
                .addComponent(passwordLabel).addComponent(passwordTxt, 200, 200, 200))
            .addGap(15));
        fcl.setVerticalGroup(fcl.createSequentialGroup().addGap(10)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(nameLabel).addComponent(dobLabel)).addGap(4)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(nameTxt, 32, 32, 32).addComponent(dobTxt, 32, 32, 32)).addGap(10)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(passportLabel).addComponent(nationalityLabel)).addGap(4)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(passportTxt, 32, 32, 32).addComponent(nationalityTxt, 32, 32, 32)).addGap(10)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(emailLabel).addComponent(phoneLabel)).addGap(4)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(emailTxt, 32, 32, 32).addComponent(phoneTxt, 32, 32, 32)).addGap(10)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(usernameLabel).addComponent(passwordLabel)).addGap(4)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(usernameTxt, 32, 32, 32).addComponent(passwordTxt, 32, 32, 32)).addGap(10)
            .addComponent(roleLabel2).addGap(4).addComponent(roleCombo, 32, 32, 32).addGap(10));

        btnPanel.setOpaque(false);
        saveBtn.setText("SAVE"); updateBtn.setText("UPDATE"); deleteBtn.setText("DELETE"); clearBtn.setText("CLEAR");
        saveBtn.addActionListener(e -> saveBtnActionPerformed(e));
        updateBtn.addActionListener(e -> updateBtnActionPerformed(e));
        deleteBtn.addActionListener(e -> deleteBtnActionPerformed(e));
        clearBtn.addActionListener(e -> clearForm());

        javax.swing.GroupLayout bpl = new javax.swing.GroupLayout(btnPanel); btnPanel.setLayout(bpl);
        bpl.setHorizontalGroup(bpl.createSequentialGroup().addComponent(saveBtn).addGap(8).addComponent(updateBtn).addGap(8).addComponent(deleteBtn).addGap(8).addComponent(clearBtn));
        bpl.setVerticalGroup(bpl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(saveBtn, 36, 36, 36).addComponent(updateBtn, 36, 36, 36).addComponent(deleteBtn, 36, 36, 36).addComponent(clearBtn, 36, 36, 36));

        tableCard.setBackground(java.awt.Color.WHITE);
        tableCard.setBorder(javax.swing.BorderFactory.createTitledBorder(
            javax.swing.BorderFactory.createLineBorder(new java.awt.Color(10, 25, 60), 1, true),
            " System Users ", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP,
            new java.awt.Font("Segoe UI", 1, 12), new java.awt.Color(10, 25, 60)));

        searchLabel.setText("Search by Name / Username / Role:");
        searchBtn.setText("SEARCH"); backBtn.setText("BACK");
        searchBtn.addActionListener(e -> searchBtnActionPerformed(e));
        backBtn.addActionListener(e -> { new DashboardForm(currentUser).setVisible(true); dispose(); });

        userTable.setModel(tableModel);
        userTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        userTable.getSelectionModel().addListSelectionListener(e -> tableRowSelected());
        tableScrollPane.setViewportView(userTable);

        javax.swing.GroupLayout tcl = new javax.swing.GroupLayout(tableCard); tableCard.setLayout(tcl);
        tcl.setHorizontalGroup(tcl.createSequentialGroup().addGap(10).addGroup(tcl.createParallelGroup()
            .addGroup(tcl.createSequentialGroup().addComponent(searchLabel).addGap(8).addComponent(searchTxt, 200, 200, 200).addGap(8).addComponent(searchBtn).addGap(20, 20, Short.MAX_VALUE).addComponent(backBtn))
            .addComponent(tableScrollPane, 0, 700, Short.MAX_VALUE)).addGap(10));
        tcl.setVerticalGroup(tcl.createSequentialGroup().addGap(10)
            .addGroup(tcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(searchLabel).addComponent(searchTxt, 32, 32, 32).addComponent(searchBtn, 32, 32, 32).addComponent(backBtn, 32, 32, 32))
            .addGap(10).addComponent(tableScrollPane, 200, 250, Short.MAX_VALUE).addGap(10));

        statusBar.setBackground(new java.awt.Color(10, 25, 60));
        statusLabel.setFont(new java.awt.Font("Segoe UI", 0, 11)); statusLabel.setForeground(new java.awt.Color(170, 185, 215)); statusLabel.setText("Ready");
        javax.swing.GroupLayout sbl = new javax.swing.GroupLayout(statusBar); statusBar.setLayout(sbl);
        sbl.setHorizontalGroup(sbl.createSequentialGroup().addGap(12).addComponent(statusLabel).addContainerGap(Short.MAX_VALUE, Short.MAX_VALUE));
        sbl.setVerticalGroup(sbl.createSequentialGroup().addGap(5).addComponent(statusLabel).addGap(5));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane()); getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup()
            .addComponent(headerPanel, 0, Short.MAX_VALUE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup().addGap(15).addGroup(layout.createParallelGroup()
                .addComponent(formCard, 0, Short.MAX_VALUE, Short.MAX_VALUE)
                .addComponent(btnPanel)
                .addComponent(tableCard, 0, Short.MAX_VALUE, Short.MAX_VALUE)).addGap(15))
            .addComponent(statusBar, 0, Short.MAX_VALUE, Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createSequentialGroup()
            .addComponent(headerPanel, -2, -2, -2).addGap(15)
            .addComponent(formCard, -2, -2, -2).addGap(10)
            .addComponent(btnPanel, -2, -2, -2).addGap(10)
            .addComponent(tableCard, 0, Short.MAX_VALUE, Short.MAX_VALUE).addGap(5)
            .addComponent(statusBar, -2, -2, -2));
        pack(); setSize(950, 800);
    }// </editor-fold>//GEN-END:initComponents

    private void saveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveBtnActionPerformed
        if (!validateInputs(true)) return;
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            PassengerService ps = (PassengerService) r.lookup("passenger-service");
            if (!ps.isPassportUnique(passportTxt.getText().trim(), 0)) {
                JOptionPane.showMessageDialog(this, "Passport number already exists.", "Business Rule", JOptionPane.ERROR_MESSAGE); return;
            }
            Passenger p = new Passenger();
            p.setFullName(nameTxt.getText().trim());
            p.setDateOfBirth(LocalDate.parse(dobTxt.getText().trim(), FMT));
            p.setNationality(nationalityTxt.getText().trim());
            p.setPassportNumber(passportTxt.getText().trim());
            p.setEmail(emailTxt.getText().trim());
            p.setPhoneNumber(phoneTxt.getText().trim());
            p.setUsername(usernameTxt.getText().trim());
            p.setPasswordHash(passwordTxt.getText().trim());
            p.setRole((ERole) roleCombo.getSelectedItem());
            p.setAccountLocked(false);
            p.setFailedOtpAttempts(0);
            Passenger saved = ps.savePassenger(p);
            if (Objects.nonNull(saved)) {
                JOptionPane.showMessageDialog(this, "User account created successfully!\nUsername: " + p.getUsername() + "\nRole: " + p.getRole(), "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm(); loadTable();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to create user.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_saveBtnActionPerformed

    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        int row = userTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a user to update.", "Validation", JOptionPane.WARNING_MESSAGE); return; }
        if (!validateInputs(false)) return;
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            PassengerService ps = (PassengerService) r.lookup("passenger-service");
            int id = (int) tableModel.getValueAt(row, 0);
            Passenger p = ps.findPassengerById(id);
            p.setFullName(nameTxt.getText().trim());
            p.setDateOfBirth(LocalDate.parse(dobTxt.getText().trim(), FMT));
            p.setNationality(nationalityTxt.getText().trim());
            p.setEmail(emailTxt.getText().trim());
            p.setPhoneNumber(phoneTxt.getText().trim());
            p.setRole((ERole) roleCombo.getSelectedItem());
            Passenger updated = ps.updatePassenger(p);
            if (Objects.nonNull(updated)) {
                JOptionPane.showMessageDialog(this, "User updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm(); loadTable();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update user.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_updateBtnActionPerformed

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        int row = userTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a user to delete.", "Validation", JOptionPane.WARNING_MESSAGE); return; }
        String role = String.valueOf(tableModel.getValueAt(row, 3));
        if (role.equals("ADMIN") && (int) tableModel.getValueAt(row, 0) == currentUser.getId()) {
            JOptionPane.showMessageDialog(this, "You cannot delete your own admin account.", "Business Rule", JOptionPane.ERROR_MESSAGE); return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Delete this user account permanently?", "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) return;
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            PassengerService ps = (PassengerService) r.lookup("passenger-service");
            int id = (int) tableModel.getValueAt(row, 0);
            if (ps.hasBookings(id)) {
                JOptionPane.showMessageDialog(this, "Cannot delete: user has existing bookings.", "Business Rule", JOptionPane.ERROR_MESSAGE); return;
            }
            Passenger p = new Passenger(); p.setId(id);
            ps.deletePassenger(p);
            JOptionPane.showMessageDialog(this, "User deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearForm(); loadTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_deleteBtnActionPerformed

    private void searchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchBtnActionPerformed
        String kw = searchTxt.getText().trim().toLowerCase();
        tableModel.setRowCount(0);
        for (Passenger p : userList) {
            if (p.getFullName().toLowerCase().contains(kw)
                    || p.getUsername().toLowerCase().contains(kw)
                    || p.getRole().toString().toLowerCase().contains(kw)) {
                tableModel.addRow(new Object[]{p.getId(), p.getFullName(), p.getUsername(), p.getRole(), p.getEmail(), p.getPhoneNumber(), p.isAccountLocked() ? "LOCKED" : "ACTIVE"});
            }
        }
        statusLabel.setText("Found " + tableModel.getRowCount() + " result(s).");
    }//GEN-LAST:event_searchBtnActionPerformed

    private void tableRowSelected() {
        int row = userTable.getSelectedRow();
        if (row < 0) return;
        nameTxt.setText(String.valueOf(tableModel.getValueAt(row, 1)));
        usernameTxt.setText(String.valueOf(tableModel.getValueAt(row, 2)));
        String roleVal = String.valueOf(tableModel.getValueAt(row, 3));
        for (int i = 0; i < roleCombo.getItemCount(); i++) {
            if (roleCombo.getItemAt(i).toString().equals(roleVal)) { roleCombo.setSelectedIndex(i); break; }
        }
        emailTxt.setText(String.valueOf(tableModel.getValueAt(row, 4)));
        phoneTxt.setText(String.valueOf(tableModel.getValueAt(row, 5)));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backBtn;
    private javax.swing.JPanel btnPanel;
    private javax.swing.JButton clearBtn;
    private javax.swing.JLabel dobLabel;
    private javax.swing.JTextField dobTxt;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JTextField emailTxt;
    private javax.swing.JPanel formCard;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel iconLabel;
    private javax.swing.JLabel nameLabel;
    private javax.swing.JTextField nameTxt;
    private javax.swing.JLabel nationalityLabel;
    private javax.swing.JTextField nationalityTxt;
    private javax.swing.JLabel passportLabel;
    private javax.swing.JTextField passportTxt;
    private javax.swing.JLabel passwordLabel;
    private javax.swing.JTextField passwordTxt;
    private javax.swing.JLabel phoneLabel;
    private javax.swing.JTextField phoneTxt;
    private javax.swing.JComboBox<ERole> roleCombo;
    private javax.swing.JLabel roleLabel2;
    private javax.swing.JButton saveBtn;
    private javax.swing.JLabel searchLabel;
    private javax.swing.JButton searchBtn;
    private javax.swing.JTextField searchTxt;
    private javax.swing.JPanel statusBar;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JLabel subTitleLabel;
    private javax.swing.JPanel tableCard;
    private javax.swing.JScrollPane tableScrollPane;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JButton updateBtn;
    private javax.swing.JLabel usernameLabel;
    private javax.swing.JTextField usernameTxt;
    private javax.swing.JTable userTable;
    // End of variables declaration//GEN-END:variables
}
