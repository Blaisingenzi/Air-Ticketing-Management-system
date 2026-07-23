package view;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.*;
import service.*;

public class FlightModule extends javax.swing.JFrame {

    private final Passenger currentUser;
    private DefaultTableModel tableModel;
    private List<Flight> flightList;
    private List<Route> routeList;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private LocalDateTime selectedDep, selectedArr;

    public FlightModule(Passenger currentUser) {
        this.currentUser = currentUser;
        initComponents();
        setLocationRelativeTo(null);
        applyTheme();
        loadRouteCombo();
        loadStatusCombo();
        loadTable();
        applyLanguage();
    }

    private void applyLanguage() {
        titleLabel.setText(LanguageManager.get("flight.title"));
        subTitleLabel.setText(LanguageManager.get("flight.subtitle"));
        flightNoLabel.setText(LanguageManager.get("flight.number"));
        aircraftLabel.setText(LanguageManager.get("flight.aircraft"));
        routeLabel.setText(LanguageManager.get("flight.route"));
        depLabel.setText(LanguageManager.get("flight.departure"));
        arrLabel.setText(LanguageManager.get("flight.arrival"));
        seatsLabel.setText(LanguageManager.get("flight.seats"));
        fareLabel.setText(LanguageManager.get("flight.fare"));
        statusLabel2.setText(LanguageManager.get("flight.status"));
        searchLabel.setText(LanguageManager.get("flight.search"));
        saveBtn.setText(LanguageManager.get("btn.save"));
        updateBtn.setText(LanguageManager.get("btn.update"));
        deleteBtn.setText(LanguageManager.get("btn.delete"));
        clearBtn.setText(LanguageManager.get("btn.clear"));
        searchBtn.setText(LanguageManager.get("btn.search"));
        backBtn.setText(LanguageManager.get("btn.back"));
    }

    private void applyTheme() {
        getContentPane().setBackground(UITheme.LIGHT_BG);
        headerPanel.setBackground(UITheme.NAVY);
        titleLabel.setFont(UITheme.FONT_TITLE);
        titleLabel.setForeground(UITheme.GOLD);
        subTitleLabel.setFont(new java.awt.Font("Segoe UI", 0, 11));
        subTitleLabel.setForeground(new java.awt.Color(170, 185, 215));
        iconLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
        iconLabel.setForeground(UITheme.GOLD);
        formCard.setBackground(UITheme.WHITE);
        tableCard.setBackground(UITheme.WHITE);
        UITheme.styleLabel(flightNoLabel); UITheme.styleLabel(aircraftLabel);
        UITheme.styleLabel(depLabel); UITheme.styleLabel(arrLabel);
        UITheme.styleLabel(seatsLabel); UITheme.styleLabel(fareLabel);
        UITheme.styleLabel(statusLabel2); UITheme.styleLabel(routeLabel);
        UITheme.styleLabel(searchLabel);
        UITheme.styleField(flightNoTxt); UITheme.styleField(aircraftTxt);
        UITheme.styleField(depTxt); UITheme.styleField(arrTxt);
        depTxt.setEditable(false); arrTxt.setEditable(false);
        UITheme.styleField(seatsTxt); UITheme.styleField(fareTxt);
        UITheme.styleField(searchTxt); UITheme.styleCombo(statusCombo); UITheme.styleCombo(routeCombo);
        UITheme.stylePrimary(saveBtn); UITheme.stylePrimary(updateBtn);
        UITheme.styleDanger(deleteBtn); UITheme.stylePrimary(clearBtn);
        UITheme.stylePrimary(searchBtn); UITheme.stylePrimary(backBtn);
        UITheme.styleTable(flightTable);
        statusBar.setBackground(UITheme.NAVY);
        statusLabel.setFont(new java.awt.Font("Segoe UI", 0, 11));
        statusLabel.setForeground(new java.awt.Color(170, 185, 215));
    }

    private void loadRouteCombo() {
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            RouteService rs = (RouteService) r.lookup("route-service");
            routeList = rs.findAllRoutes();
            routeCombo.removeAllItems();
            for (Route route : routeList) routeCombo.addItem(route);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Failed to load routes: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadStatusCombo() {
        statusCombo.removeAllItems();
        for (EFlightStatus s : EFlightStatus.values()) statusCombo.addItem(s);
    }

    private void loadTable() {
        try {
            tableModel.setRowCount(0);
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            FlightService fs = (FlightService) r.lookup("flight-service");
            flightList = fs.findAllFlights();
            for (Flight f : flightList) {
                tableModel.addRow(new Object[]{
                    f.getId(), f.getFlightNumber(), f.getRoute() != null ? f.getRoute().toString() : "",
                    f.getDepartureTime() != null ? f.getDepartureTime().format(FMT) : "",
                    f.getArrivalTime() != null ? f.getArrivalTime().format(FMT) : "",
                    f.getTotalSeats(), f.getAvailableSeats(), f.getBaseFare(), f.getStatus()
                });
            }
            statusLabel.setText("Loaded " + flightList.size() + " flights.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Failed to load flights: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean validateInputs() {
        if (flightNoTxt.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(this, "Flight number is required.", "Validation", JOptionPane.WARNING_MESSAGE); return false; }
        if (routeCombo.getSelectedItem() == null) { JOptionPane.showMessageDialog(this, "Please select a route.", "Validation", JOptionPane.WARNING_MESSAGE); return false; }
        Route sel = (Route) routeCombo.getSelectedItem();
        if (sel.getOriginCode().equals(sel.getDestinationCode())) { JOptionPane.showMessageDialog(this, "Origin and destination airports must differ.", "Business Rule", JOptionPane.WARNING_MESSAGE); return false; }
        if (selectedDep == null) { JOptionPane.showMessageDialog(this, "Please select a departure date & time.", "Validation", JOptionPane.WARNING_MESSAGE); return false; }
        if (selectedDep.isBefore(LocalDateTime.now())) { JOptionPane.showMessageDialog(this, "Departure time cannot be in the past.", "Business Rule", JOptionPane.WARNING_MESSAGE); return false; }
        if (selectedArr == null) { JOptionPane.showMessageDialog(this, "Please select an arrival date & time.", "Validation", JOptionPane.WARNING_MESSAGE); return false; }
        try { int s = Integer.parseInt(seatsTxt.getText().trim()); if (s <= 0) throw new NumberFormatException(); } catch (NumberFormatException e) { JOptionPane.showMessageDialog(this, "Total seats must be a positive number.", "Validation", JOptionPane.WARNING_MESSAGE); return false; }
        try { double f = Double.parseDouble(fareTxt.getText().trim()); if (f <= 0) throw new NumberFormatException(); } catch (NumberFormatException e) { JOptionPane.showMessageDialog(this, "Base fare must be a positive number.", "Validation", JOptionPane.WARNING_MESSAGE); return false; }
        return true;
    }

    private Flight buildFlight() {
        Flight f = new Flight();
        f.setFlightNumber(flightNoTxt.getText().trim());
        f.setAircraftType(aircraftTxt.getText().trim());
        f.setDepartureTime(selectedDep);
        f.setArrivalTime(selectedArr);
        int seats = Integer.parseInt(seatsTxt.getText().trim());
        f.setTotalSeats(seats); f.setAvailableSeats(seats);
        f.setBaseFare(Double.parseDouble(fareTxt.getText().trim()));
        f.setStatus((EFlightStatus) statusCombo.getSelectedItem());
        f.setRoute((Route) routeCombo.getSelectedItem());
        return f;
    }

    private void clearForm() {
        flightNoTxt.setText(""); aircraftTxt.setText(""); depTxt.setText(""); arrTxt.setText("");
        seatsTxt.setText(""); fareTxt.setText(""); searchTxt.setText("");
        selectedDep = null; selectedArr = null;
        if (statusCombo.getItemCount() > 0) statusCombo.setSelectedIndex(0);
        if (routeCombo.getItemCount() > 0) routeCombo.setSelectedIndex(0);
        flightTable.clearSelection();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{"ID","Flight No","Route","Departure","Arrival","Total Seats","Avail. Seats","Fare","Status"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        headerPanel = new javax.swing.JPanel();
        iconLabel = new javax.swing.JLabel();
        titleLabel = new javax.swing.JLabel();
        subTitleLabel = new javax.swing.JLabel();
        formCard = new javax.swing.JPanel();
        flightNoLabel = new javax.swing.JLabel();
        flightNoTxt = new javax.swing.JTextField();
        aircraftLabel = new javax.swing.JLabel();
        aircraftTxt = new javax.swing.JTextField();
        routeLabel = new javax.swing.JLabel();
        routeCombo = new javax.swing.JComboBox<>();
        depLabel = new javax.swing.JLabel();
        depTxt = new javax.swing.JTextField();
        arrLabel = new javax.swing.JLabel();
        arrTxt = new javax.swing.JTextField();
        seatsLabel = new javax.swing.JLabel();
        seatsTxt = new javax.swing.JTextField();
        fareLabel = new javax.swing.JLabel();
        fareTxt = new javax.swing.JTextField();
        statusLabel2 = new javax.swing.JLabel();
        statusCombo = new javax.swing.JComboBox<>();
        btnPanel = new javax.swing.JPanel();
        saveBtn = new javax.swing.JButton();
        updateBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();
        clearBtn = new javax.swing.JButton();
        tableCard = new javax.swing.JPanel();
        searchLabel = new javax.swing.JLabel();
        searchTxt = new javax.swing.JTextField();
        searchBtn = new javax.swing.JButton();
        tableScrollPane = new javax.swing.JScrollPane();
        flightTable = new javax.swing.JTable();
        backBtn = new javax.swing.JButton();
        statusBar = new javax.swing.JPanel();
        statusLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Flight Management");

        headerPanel.setBackground(new java.awt.Color(10, 25, 60));
        iconLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24)); iconLabel.setForeground(new java.awt.Color(212,175,55)); iconLabel.setText("");
        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 20)); titleLabel.setForeground(new java.awt.Color(212,175,55)); titleLabel.setText("FLIGHT MANAGEMENT");
        subTitleLabel.setFont(new java.awt.Font("Segoe UI", 0, 11)); subTitleLabel.setForeground(new java.awt.Color(170,185,215)); subTitleLabel.setText("Create, update, delete and search flight records");

        javax.swing.GroupLayout hpl = new javax.swing.GroupLayout(headerPanel); headerPanel.setLayout(hpl);
        hpl.setHorizontalGroup(hpl.createSequentialGroup().addGap(20).addComponent(iconLabel).addGap(12).addGroup(hpl.createParallelGroup().addComponent(titleLabel).addComponent(subTitleLabel)).addContainerGap(Short.MAX_VALUE, Short.MAX_VALUE));
        hpl.setVerticalGroup(hpl.createSequentialGroup().addGap(12).addGroup(hpl.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(iconLabel).addGroup(hpl.createSequentialGroup().addComponent(titleLabel).addGap(3).addComponent(subTitleLabel))).addGap(12));

        formCard.setBackground(java.awt.Color.WHITE);
        formCard.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(10,25,60),1,true)," Flight Details ", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Segoe UI",1,12), new java.awt.Color(10,25,60)));

        flightNoLabel.setText("Flight Number *"); aircraftLabel.setText("Aircraft Type");
        routeLabel.setText("Route *"); depLabel.setText("Departure *");
        arrLabel.setText("Arrival *"); seatsLabel.setText("Total Seats *");
        fareLabel.setText("Base Fare (USD) *"); statusLabel2.setText("Status *");

        depPickerBtn = new javax.swing.JButton("...");
        arrPickerBtn = new javax.swing.JButton("...");
        depPickerBtn.setToolTipText("Pick departure date & time");
        arrPickerBtn.setToolTipText("Pick arrival date & time");
        depPickerBtn.addActionListener(e -> {
            LocalDateTime picked = DateTimePicker.show(this, selectedDep);
            if (picked != null) { selectedDep = picked; depTxt.setText(picked.format(FMT)); }
        });
        arrPickerBtn.addActionListener(e -> {
            LocalDateTime picked = DateTimePicker.show(this, selectedArr);
            if (picked != null) { selectedArr = picked; arrTxt.setText(picked.format(FMT)); }
        });

        javax.swing.JPanel depRow = new javax.swing.JPanel(new java.awt.BorderLayout(4,0));
        depRow.setOpaque(false); depRow.add(depTxt, java.awt.BorderLayout.CENTER); depRow.add(depPickerBtn, java.awt.BorderLayout.EAST);
        javax.swing.JPanel arrRow = new javax.swing.JPanel(new java.awt.BorderLayout(4,0));
        arrRow.setOpaque(false); arrRow.add(arrTxt, java.awt.BorderLayout.CENTER); arrRow.add(arrPickerBtn, java.awt.BorderLayout.EAST);

        javax.swing.GroupLayout fcl = new javax.swing.GroupLayout(formCard); formCard.setLayout(fcl);
        javax.swing.JLabel spacer1 = new javax.swing.JLabel();
        javax.swing.JLabel spacer2 = new javax.swing.JLabel();
        fcl.setHorizontalGroup(fcl.createSequentialGroup().addGap(15).addGroup(fcl.createParallelGroup().addComponent(flightNoLabel).addComponent(flightNoTxt,200,200,200).addComponent(routeLabel).addComponent(routeCombo,200,200,200).addComponent(depLabel).addComponent(depRow,200,200,200).addComponent(seatsLabel).addComponent(seatsTxt,200,200,200).addComponent(statusLabel2).addComponent(statusCombo,200,200,200)).addGap(20).addGroup(fcl.createParallelGroup().addComponent(aircraftLabel).addComponent(aircraftTxt,200,200,200).addComponent(spacer1).addComponent(spacer2).addComponent(arrLabel).addComponent(arrRow,200,200,200).addComponent(fareLabel).addComponent(fareTxt,200,200,200)).addGap(15));
        fcl.setVerticalGroup(fcl.createSequentialGroup().addGap(10)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(flightNoLabel).addComponent(aircraftLabel)).addGap(4)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(flightNoTxt,32,32,32).addComponent(aircraftTxt,32,32,32)).addGap(10)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(routeLabel).addComponent(spacer1)).addGap(4)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(routeCombo,32,32,32).addComponent(spacer2,32,32,32)).addGap(10)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(depLabel).addComponent(arrLabel)).addGap(4)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(depRow,32,32,32).addComponent(arrRow,32,32,32)).addGap(10)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(seatsLabel).addComponent(fareLabel)).addGap(4)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(seatsTxt,32,32,32).addComponent(fareTxt,32,32,32)).addGap(10)
            .addComponent(statusLabel2).addGap(4).addComponent(statusCombo,32,32,32).addGap(10));

        btnPanel.setOpaque(false);
        saveBtn.setText("SAVE"); updateBtn.setText("UPDATE"); deleteBtn.setText("DELETE"); clearBtn.setText("CLEAR");
        saveBtn.addActionListener(e -> saveBtnActionPerformed(e));
        updateBtn.addActionListener(e -> updateBtnActionPerformed(e));
        deleteBtn.addActionListener(e -> deleteBtnActionPerformed(e));
        clearBtn.addActionListener(e -> clearForm());

        javax.swing.GroupLayout bpl = new javax.swing.GroupLayout(btnPanel); btnPanel.setLayout(bpl);
        bpl.setHorizontalGroup(bpl.createSequentialGroup().addComponent(saveBtn).addGap(8).addComponent(updateBtn).addGap(8).addComponent(deleteBtn).addGap(8).addComponent(clearBtn));
        bpl.setVerticalGroup(bpl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(saveBtn,36,36,36).addComponent(updateBtn,36,36,36).addComponent(deleteBtn,36,36,36).addComponent(clearBtn,36,36,36));

        tableCard.setBackground(java.awt.Color.WHITE);
        tableCard.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(10,25,60),1,true)," Flight Records ", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Segoe UI",1,12), new java.awt.Color(10,25,60)));
        searchLabel.setText("Search by Flight No / Route:");
        searchBtn.setText("SEARCH"); backBtn.setText("BACK");
        searchBtn.addActionListener(e -> searchBtnActionPerformed(e));
        backBtn.addActionListener(e -> { new DashboardForm(currentUser).setVisible(true); dispose(); });

        flightTable.setModel(tableModel);
        flightTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        flightTable.getSelectionModel().addListSelectionListener(e -> tableRowSelected());
        tableScrollPane.setViewportView(flightTable);

        javax.swing.GroupLayout tcl = new javax.swing.GroupLayout(tableCard); tableCard.setLayout(tcl);
        tcl.setHorizontalGroup(tcl.createSequentialGroup().addGap(10).addGroup(tcl.createParallelGroup().addGroup(tcl.createSequentialGroup().addComponent(searchLabel).addGap(8).addComponent(searchTxt,200,200,200).addGap(8).addComponent(searchBtn).addGap(20,20,Short.MAX_VALUE).addComponent(backBtn)).addComponent(tableScrollPane,0,700,Short.MAX_VALUE)).addGap(10));
        tcl.setVerticalGroup(tcl.createSequentialGroup().addGap(10).addGroup(tcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(searchLabel).addComponent(searchTxt,32,32,32).addComponent(searchBtn,32,32,32).addComponent(backBtn,32,32,32)).addGap(10).addComponent(tableScrollPane,200,250,Short.MAX_VALUE).addGap(10));

        statusBar.setBackground(new java.awt.Color(10,25,60));
        statusLabel.setFont(new java.awt.Font("Segoe UI",0,11)); statusLabel.setForeground(new java.awt.Color(170,185,215)); statusLabel.setText("Ready");
        javax.swing.GroupLayout sbl = new javax.swing.GroupLayout(statusBar); statusBar.setLayout(sbl);
        sbl.setHorizontalGroup(sbl.createSequentialGroup().addGap(12).addComponent(statusLabel).addContainerGap(Short.MAX_VALUE, Short.MAX_VALUE));
        sbl.setVerticalGroup(sbl.createSequentialGroup().addGap(5).addComponent(statusLabel).addGap(5));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane()); getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup().addComponent(headerPanel,0,Short.MAX_VALUE,Short.MAX_VALUE).addGroup(layout.createSequentialGroup().addGap(15).addGroup(layout.createParallelGroup().addComponent(formCard,0,Short.MAX_VALUE,Short.MAX_VALUE).addComponent(btnPanel).addComponent(tableCard,0,Short.MAX_VALUE,Short.MAX_VALUE)).addGap(15)).addComponent(statusBar,0,Short.MAX_VALUE,Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createSequentialGroup().addComponent(headerPanel,-2,-2,-2).addGap(15).addComponent(formCard,-2,-2,-2).addGap(10).addComponent(btnPanel,-2,-2,-2).addGap(10).addComponent(tableCard,0,Short.MAX_VALUE,Short.MAX_VALUE).addGap(5).addComponent(statusBar,-2,-2,-2));
        pack();
        setSize(900, 750);
    }// </editor-fold>//GEN-END:initComponents

    private void saveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveBtnActionPerformed
        if (!validateInputs()) return;
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            FlightService fs = (FlightService) r.lookup("flight-service");
            Flight f = buildFlight();
            Flight saved = fs.saveFlight(f);
            if (Objects.nonNull(saved)) {
                JOptionPane.showMessageDialog(this, "Flight saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm(); loadTable();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save flight.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_saveBtnActionPerformed

    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        int row = flightTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Please select a flight to update.", "Validation", JOptionPane.WARNING_MESSAGE); return; }
        if (!validateInputs()) return;
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            FlightService fs = (FlightService) r.lookup("flight-service");
            int id = (int) tableModel.getValueAt(row, 0);
            Flight f = buildFlight(); f.setId(id);
            Flight updated = fs.updateFlight(f);
            if (Objects.nonNull(updated)) {
                JOptionPane.showMessageDialog(this, "Flight updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm(); loadTable();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update flight.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_updateBtnActionPerformed

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        int row = flightTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Please select a flight to delete.", "Validation", JOptionPane.WARNING_MESSAGE); return; }
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this flight?", "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) return;
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            FlightService fs = (FlightService) r.lookup("flight-service");
            int id = (int) tableModel.getValueAt(row, 0);
            if (fs.hasActiveBookings(id)) { JOptionPane.showMessageDialog(this, "Cannot delete: flight has active bookings.", "Business Rule", JOptionPane.ERROR_MESSAGE); return; }
            Flight f = new Flight(); f.setId(id);
            fs.deleteFlight(f);
            JOptionPane.showMessageDialog(this, "Flight deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearForm(); loadTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_deleteBtnActionPerformed

    private void searchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchBtnActionPerformed
        String keyword = searchTxt.getText().trim().toLowerCase();
        tableModel.setRowCount(0);
        for (Flight f : flightList) {
            String route = f.getRoute() != null ? f.getRoute().toString().toLowerCase() : "";
            if (f.getFlightNumber().toLowerCase().contains(keyword) || route.contains(keyword)) {
                tableModel.addRow(new Object[]{f.getId(), f.getFlightNumber(), f.getRoute() != null ? f.getRoute().toString() : "",
                    f.getDepartureTime() != null ? f.getDepartureTime().format(FMT) : "",
                    f.getArrivalTime() != null ? f.getArrivalTime().format(FMT) : "",
                    f.getTotalSeats(), f.getAvailableSeats(), f.getBaseFare(), f.getStatus()});
            }
        }
        statusLabel.setText("Found " + tableModel.getRowCount() + " result(s).");
    }//GEN-LAST:event_searchBtnActionPerformed

    private void tableRowSelected() {
        int row = flightTable.getSelectedRow();
        if (row < 0) return;
        flightNoTxt.setText(String.valueOf(tableModel.getValueAt(row, 1)));
        String dep = String.valueOf(tableModel.getValueAt(row, 3));
        String arr = String.valueOf(tableModel.getValueAt(row, 4));
        depTxt.setText(dep); arrTxt.setText(arr);
        try { selectedDep = LocalDateTime.parse(dep, FMT); } catch (Exception ex) { selectedDep = null; }
        try { selectedArr = LocalDateTime.parse(arr, FMT); } catch (Exception ex) { selectedArr = null; }
        seatsTxt.setText(String.valueOf(tableModel.getValueAt(row, 5)));
        fareTxt.setText(String.valueOf(tableModel.getValueAt(row, 7)));
        String statusVal = String.valueOf(tableModel.getValueAt(row, 8));
        for (int i = 0; i < statusCombo.getItemCount(); i++) {
            if (statusCombo.getItemAt(i).toString().equals(statusVal)) { statusCombo.setSelectedIndex(i); break; }
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel aircraftLabel;
    private javax.swing.JTextField aircraftTxt;
    private javax.swing.JLabel arrLabel;
    private javax.swing.JButton arrPickerBtn;
    private javax.swing.JTextField arrTxt;
    private javax.swing.JButton backBtn;
    private javax.swing.JPanel btnPanel;
    private javax.swing.JButton clearBtn;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JLabel depLabel;
    private javax.swing.JButton depPickerBtn;
    private javax.swing.JTextField depTxt;
    private javax.swing.JLabel fareLabel;
    private javax.swing.JTextField fareTxt;
    private javax.swing.JLabel flightNoLabel;
    private javax.swing.JTextField flightNoTxt;
    private javax.swing.JTable flightTable;
    private javax.swing.JPanel formCard;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel iconLabel;
    private javax.swing.JComboBox routeCombo;
    private javax.swing.JLabel routeLabel;
    private javax.swing.JButton saveBtn;
    private javax.swing.JButton searchBtn;
    private javax.swing.JLabel searchLabel;
    private javax.swing.JTextField searchTxt;
    private javax.swing.JLabel seatsLabel;
    private javax.swing.JTextField seatsTxt;
    private javax.swing.JPanel statusBar;
    private javax.swing.JComboBox statusCombo;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JLabel statusLabel2;
    private javax.swing.JLabel subTitleLabel;
    private javax.swing.JPanel tableCard;
    private javax.swing.JScrollPane tableScrollPane;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JButton updateBtn;
    // End of variables declaration//GEN-END:variables
}
