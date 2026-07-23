package view;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import model.*;
import service.*;

public class BookingModule extends javax.swing.JFrame {

    private final Passenger currentUser;
    private DefaultTableModel tableModel;
    private List<Booking> bookingList;
    private List<Flight> flightList;
    private List<Passenger> passengerList;
    private final List<Passenger> selectedPassengers = new ArrayList<>();
    private DefaultListModel<Passenger> searchResultModel = new DefaultListModel<>();
    private JTextField passengerSearchTxt;
    private JList<Passenger> passengerDropList;
    private JPopupMenu passengerPopup;
    private JPanel selectedTagsPanel;
    private JScrollPane tagsScrollPane;

    public BookingModule(Passenger currentUser) {
        this.currentUser = currentUser;
        initComponents();
        setLocationRelativeTo(null);
        applyTheme();
        loadFlightCombo();
        loadPassengerList();
        loadClassCombo();
        loadStatusCombo();
        loadTable();
        applyLanguage();
    }

    private void applyLanguage() {
        titleLabel.setText(LanguageManager.get("book.title"));
        subTitleLabel.setText(LanguageManager.get("book.subtitle"));
        flightLabel.setText(LanguageManager.get("book.flight"));
        passengerLabel.setText(LanguageManager.get("book.passengers"));
        seatsLabel.setText(LanguageManager.get("book.seats"));
        classLabel.setText(LanguageManager.get("book.class"));
        statusLabel2.setText(LanguageManager.get("book.status"));
        searchLabel.setText(LanguageManager.get("book.search"));
        saveBtn.setText(LanguageManager.get("btn.save"));
        updateBtn.setText(LanguageManager.get("btn.update"));
        deleteBtn.setText(LanguageManager.get("btn.delete"));
        cancelBtn.setText(LanguageManager.get("book.cancel"));
        clearBtn.setText(LanguageManager.get("btn.clear"));
        searchBtn.setText(LanguageManager.get("btn.search"));
        backBtn.setText(LanguageManager.get("btn.back"));
    }

    private void applyTheme() {
        getContentPane().setBackground(UITheme.LIGHT_BG);
        headerPanel.setBackground(UITheme.NAVY);
        titleLabel.setFont(UITheme.FONT_TITLE); titleLabel.setForeground(UITheme.GOLD);
        subTitleLabel.setFont(new java.awt.Font("Segoe UI",0,11)); subTitleLabel.setForeground(new java.awt.Color(170,185,215));
        iconLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24)); iconLabel.setForeground(UITheme.GOLD);
        formCard.setBackground(UITheme.WHITE); tableCard.setBackground(UITheme.WHITE);
        UITheme.styleLabel(flightLabel); UITheme.styleLabel(seatsLabel);
        UITheme.styleLabel(classLabel); UITheme.styleLabel(statusLabel2); UITheme.styleLabel(searchLabel);
        UITheme.styleField(seatsTxt); UITheme.styleField(searchTxt);
        UITheme.styleCombo(flightCombo); UITheme.styleCombo(classCombo); UITheme.styleCombo(statusCombo);
        UITheme.stylePrimary(saveBtn); UITheme.stylePrimary(updateBtn);
        UITheme.styleDanger(deleteBtn); UITheme.styleDanger(cancelBtn);
        UITheme.stylePrimary(clearBtn); UITheme.stylePrimary(searchBtn); UITheme.stylePrimary(backBtn);
        UITheme.styleTable(bookingTable);
        statusBar.setBackground(UITheme.NAVY);
        statusLabel.setFont(new java.awt.Font("Segoe UI",0,11)); statusLabel.setForeground(new java.awt.Color(170,185,215));
    }

    private void loadFlightCombo() {
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            FlightService fs = (FlightService) r.lookup("flight-service");
            flightList = fs.findAllFlights();
            flightCombo.removeAllItems();
            for (Flight f : flightList) flightCombo.addItem(f);
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Failed to load flights: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }

    private void loadPassengerList() {
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            PassengerService ps = (PassengerService) r.lookup("passenger-service");
            passengerList = ps.findAllPassengers();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Failed to load passengers: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }

    private void filterPassengerDropdown(String query) {
        searchResultModel.clear();
        if (query.trim().isEmpty()) { passengerPopup.setVisible(false); return; }
        String q = query.trim().toLowerCase();
        int count = 0;
        for (Passenger p : passengerList) {
            if (selectedPassengers.contains(p)) continue;
            if (p.getFullName().toLowerCase().contains(q) || p.getPassportNumber().toLowerCase().contains(q)) {
                searchResultModel.addElement(p);
                if (++count == 8) break;
            }
        }
        if (searchResultModel.isEmpty()) { passengerPopup.setVisible(false); return; }
        passengerPopup.show(passengerSearchTxt, 0, passengerSearchTxt.getHeight());
    }

    private void addPassengerTag(Passenger p) {
        selectedPassengers.add(p);
        JPanel tag = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 4, 2));
        tag.setBackground(new java.awt.Color(10, 25, 60));
        tag.setBorder(BorderFactory.createEmptyBorder(2, 6, 2, 4));
        tag.putClientProperty("passenger", p);
        JLabel lbl = new JLabel(p.getFullName() + " (" + p.getPassportNumber() + ")");
        lbl.setForeground(java.awt.Color.WHITE);
        lbl.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 11));
        JButton remove = new JButton("x");
        remove.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 10));
        remove.setForeground(new java.awt.Color(212, 175, 55));
        remove.setBackground(new java.awt.Color(10, 25, 60));
        remove.setBorderPainted(false); remove.setFocusPainted(false);
        remove.setMargin(new java.awt.Insets(0,3,0,3));
        remove.addActionListener(e -> {
            selectedPassengers.remove(p);
            selectedTagsPanel.remove(tag);
            selectedTagsPanel.revalidate(); selectedTagsPanel.repaint();
        });
        tag.add(lbl); tag.add(remove);
        selectedTagsPanel.add(tag);
        selectedTagsPanel.revalidate(); selectedTagsPanel.repaint();
        passengerSearchTxt.setText("");
        passengerPopup.setVisible(false);
    }

    private void loadClassCombo() {
        classCombo.removeAllItems();
        for (ETicketClass c : ETicketClass.values()) classCombo.addItem(c);
    }

    private void loadStatusCombo() {
        statusCombo.removeAllItems();
        for (EBookingStatus s : EBookingStatus.values()) statusCombo.addItem(s);
    }

    private void loadTable() {
        try {
            tableModel.setRowCount(0);
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            BookingService bs = (BookingService) r.lookup("booking-service");
            bookingList = bs.findAllBookings();
            for (Booking b : bookingList) {
                tableModel.addRow(new Object[]{b.getId(), b.getBookingReference(),
                    b.getFlight() != null ? b.getFlight().getFlightNumber() : "",
                    b.getSeatsReserved(), b.getTicketClass(), b.getTotalAmount(), b.getStatus(),
                    b.getBookingDate() != null ? b.getBookingDate().toString() : ""});
            }
            statusLabel.setText("Loaded "+bookingList.size()+" bookings.");
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Failed to load bookings: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }

    private boolean validateInputs() {
        if (flightCombo.getSelectedItem() == null) { JOptionPane.showMessageDialog(this,"Please select a flight.","Validation",JOptionPane.WARNING_MESSAGE); return false; }
        Flight f = (Flight) flightCombo.getSelectedItem();
        if (f.getDepartureTime() != null && f.getDepartureTime().isBefore(LocalDateTime.now())) { JOptionPane.showMessageDialog(this,"Cannot book a flight that has already departed.","Business Rule",JOptionPane.WARNING_MESSAGE); return false; }
        if (selectedPassengers.isEmpty()) { JOptionPane.showMessageDialog(this,"Please select at least one passenger.","Validation",JOptionPane.WARNING_MESSAGE); return false; }
        try { int s = Integer.parseInt(seatsTxt.getText().trim()); if (s <= 0) throw new NumberFormatException();
            if (s > f.getAvailableSeats()) { JOptionPane.showMessageDialog(this,"Not enough available seats. Available: "+f.getAvailableSeats(),"Business Rule",JOptionPane.WARNING_MESSAGE); return false; }
        } catch (NumberFormatException e) { JOptionPane.showMessageDialog(this,"Seats must be a positive number.","Validation",JOptionPane.WARNING_MESSAGE); return false; }
        return true;
    }

    private void clearForm() {
        seatsTxt.setText(""); searchTxt.setText("");
        if (flightCombo.getItemCount() > 0) flightCombo.setSelectedIndex(0);
        if (classCombo.getItemCount() > 0) classCombo.setSelectedIndex(0);
        if (statusCombo.getItemCount() > 0) statusCombo.setSelectedIndex(0);
        selectedPassengers.clear();
        selectedTagsPanel.removeAll(); selectedTagsPanel.revalidate(); selectedTagsPanel.repaint();
        passengerSearchTxt.setText("");
        bookingTable.clearSelection();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{"ID","Reference","Flight","Seats","Class","Amount","Status","Date"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        headerPanel = new javax.swing.JPanel();
        iconLabel = new javax.swing.JLabel();
        titleLabel = new javax.swing.JLabel();
        subTitleLabel = new javax.swing.JLabel();
        formCard = new javax.swing.JPanel();
        flightLabel = new javax.swing.JLabel();
        flightCombo = new javax.swing.JComboBox<>();
        passengerLabel = new javax.swing.JLabel();
        seatsLabel = new javax.swing.JLabel();
        seatsTxt = new javax.swing.JTextField();
        classLabel = new javax.swing.JLabel();
        classCombo = new javax.swing.JComboBox<>();
        statusLabel2 = new javax.swing.JLabel();
        statusCombo = new javax.swing.JComboBox<>();
        btnPanel = new javax.swing.JPanel();
        saveBtn = new javax.swing.JButton();
        updateBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();
        cancelBtn = new javax.swing.JButton();
        clearBtn = new javax.swing.JButton();
        tableCard = new javax.swing.JPanel();
        searchLabel = new javax.swing.JLabel();
        searchTxt = new javax.swing.JTextField();
        searchBtn = new javax.swing.JButton();
        backBtn = new javax.swing.JButton();
        tableScrollPane = new javax.swing.JScrollPane();
        bookingTable = new javax.swing.JTable();
        statusBar = new javax.swing.JPanel();
        statusLabel = new javax.swing.JLabel();

        // --- Passenger search popup ---
        passengerSearchTxt = new javax.swing.JTextField();
        passengerSearchTxt.setFont(new java.awt.Font("Segoe UI", 0, 12));
        passengerSearchTxt.putClientProperty("JTextField.placeholderText", "Type name or passport to search...");
        UITheme.styleField(passengerSearchTxt);

        passengerDropList = new JList<>(searchResultModel);
        passengerDropList.setFont(new java.awt.Font("Segoe UI", 0, 12));
        passengerDropList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        passengerDropList.setFixedCellHeight(28);
        passengerDropList.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                Passenger p = passengerDropList.getSelectedValue();
                if (p != null) addPassengerTag(p);
            }
        });

        passengerPopup = new JPopupMenu();
        passengerPopup.setBorder(BorderFactory.createLineBorder(new java.awt.Color(10,25,60)));
        JScrollPane dropScroll = new JScrollPane(passengerDropList);
        dropScroll.setPreferredSize(new java.awt.Dimension(300, 180));
        dropScroll.setBorder(null);
        passengerPopup.add(dropScroll);

        passengerSearchTxt.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { filterPassengerDropdown(passengerSearchTxt.getText()); }
            public void removeUpdate(DocumentEvent e) { filterPassengerDropdown(passengerSearchTxt.getText()); }
            public void changedUpdate(DocumentEvent e) {}
        });

        selectedTagsPanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 4, 4));
        selectedTagsPanel.setBackground(new java.awt.Color(245, 247, 252));
        selectedTagsPanel.setBorder(BorderFactory.createLineBorder(new java.awt.Color(200, 210, 230)));
        tagsScrollPane = new JScrollPane(selectedTagsPanel);
        tagsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        tagsScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        tagsScrollPane.setBorder(null);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Booking Management");

        headerPanel.setBackground(new java.awt.Color(10,25,60));
        iconLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24)); iconLabel.setForeground(new java.awt.Color(212,175,55)); iconLabel.setText("");
        titleLabel.setFont(new java.awt.Font("Segoe UI",1,20)); titleLabel.setForeground(new java.awt.Color(212,175,55)); titleLabel.setText("BOOKING MANAGEMENT");
        subTitleLabel.setFont(new java.awt.Font("Segoe UI",0,11)); subTitleLabel.setForeground(new java.awt.Color(170,185,215)); subTitleLabel.setText("Create, confirm, cancel and manage flight bookings");

        javax.swing.GroupLayout hpl = new javax.swing.GroupLayout(headerPanel); headerPanel.setLayout(hpl);
        hpl.setHorizontalGroup(hpl.createSequentialGroup().addGap(20).addComponent(iconLabel).addGap(12).addGroup(hpl.createParallelGroup().addComponent(titleLabel).addComponent(subTitleLabel)).addContainerGap(Short.MAX_VALUE,Short.MAX_VALUE));
        hpl.setVerticalGroup(hpl.createSequentialGroup().addGap(12).addGroup(hpl.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(iconLabel).addGroup(hpl.createSequentialGroup().addComponent(titleLabel).addGap(3).addComponent(subTitleLabel))).addGap(12));

        formCard.setBackground(java.awt.Color.WHITE);
        formCard.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(10,25,60),1,true)," Booking Details ", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Segoe UI",1,12), new java.awt.Color(10,25,60)));

        flightLabel.setText("Flight *"); passengerLabel = new javax.swing.JLabel("Passengers * (search & select)");
        UITheme.styleLabel(passengerLabel);
        seatsLabel.setText("Seats Reserved *"); classLabel.setText("Ticket Class *"); statusLabel2.setText("Status *");

        javax.swing.GroupLayout fcl = new javax.swing.GroupLayout(formCard); formCard.setLayout(fcl);
        fcl.setHorizontalGroup(fcl.createSequentialGroup().addGap(15)
            .addGroup(fcl.createParallelGroup().addComponent(flightLabel).addComponent(flightCombo,300,300,300).addComponent(seatsLabel).addComponent(seatsTxt,300,300,300).addComponent(classLabel).addComponent(classCombo,300,300,300).addComponent(statusLabel2).addComponent(statusCombo,300,300,300))
            .addGap(20)
            .addGroup(fcl.createParallelGroup().addComponent(passengerLabel).addComponent(passengerSearchTxt,280,280,280).addComponent(tagsScrollPane,280,280,280))
            .addGap(15));
        fcl.setVerticalGroup(fcl.createSequentialGroup().addGap(10)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(fcl.createSequentialGroup().addComponent(flightLabel).addGap(4).addComponent(flightCombo,32,32,32).addGap(10).addComponent(seatsLabel).addGap(4).addComponent(seatsTxt,32,32,32).addGap(10).addComponent(classLabel).addGap(4).addComponent(classCombo,32,32,32).addGap(10).addComponent(statusLabel2).addGap(4).addComponent(statusCombo,32,32,32))
                .addGroup(fcl.createSequentialGroup().addComponent(passengerLabel).addGap(4).addComponent(passengerSearchTxt,32,32,32).addGap(6).addComponent(tagsScrollPane,120,120,120)))
            .addGap(10));

        btnPanel.setOpaque(false);
        saveBtn.setText("SAVE"); updateBtn.setText("UPDATE"); deleteBtn.setText("DELETE");
        cancelBtn.setText("CANCEL BOOKING"); clearBtn.setText("CLEAR");
        saveBtn.addActionListener(e -> saveBtnActionPerformed(e));
        updateBtn.addActionListener(e -> updateBtnActionPerformed(e));
        deleteBtn.addActionListener(e -> deleteBtnActionPerformed(e));
        cancelBtn.addActionListener(e -> cancelBtnActionPerformed(e));
        clearBtn.addActionListener(e -> clearForm());

        javax.swing.GroupLayout bpl = new javax.swing.GroupLayout(btnPanel); btnPanel.setLayout(bpl);
        bpl.setHorizontalGroup(bpl.createSequentialGroup().addComponent(saveBtn).addGap(8).addComponent(updateBtn).addGap(8).addComponent(deleteBtn).addGap(8).addComponent(cancelBtn).addGap(8).addComponent(clearBtn));
        bpl.setVerticalGroup(bpl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(saveBtn,36,36,36).addComponent(updateBtn,36,36,36).addComponent(deleteBtn,36,36,36).addComponent(cancelBtn,36,36,36).addComponent(clearBtn,36,36,36));

        tableCard.setBackground(java.awt.Color.WHITE);
        tableCard.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(10,25,60),1,true)," Booking Records ", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Segoe UI",1,12), new java.awt.Color(10,25,60)));
        searchLabel.setText("Search by Reference / Flight:");
        searchBtn.setText("SEARCH"); backBtn.setText("BACK");
        searchBtn.addActionListener(e -> searchBtnActionPerformed(e));
        backBtn.addActionListener(e -> { new DashboardForm(currentUser).setVisible(true); dispose(); });

        bookingTable.setModel(tableModel);
        bookingTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        bookingTable.getSelectionModel().addListSelectionListener(e -> tableRowSelected());
        tableScrollPane.setViewportView(bookingTable);

        javax.swing.GroupLayout tcl = new javax.swing.GroupLayout(tableCard); tableCard.setLayout(tcl);
        tcl.setHorizontalGroup(tcl.createSequentialGroup().addGap(10).addGroup(tcl.createParallelGroup().addGroup(tcl.createSequentialGroup().addComponent(searchLabel).addGap(8).addComponent(searchTxt,200,200,200).addGap(8).addComponent(searchBtn).addGap(20,20,Short.MAX_VALUE).addComponent(backBtn)).addComponent(tableScrollPane,0,700,Short.MAX_VALUE)).addGap(10));
        tcl.setVerticalGroup(tcl.createSequentialGroup().addGap(10).addGroup(tcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(searchLabel).addComponent(searchTxt,32,32,32).addComponent(searchBtn,32,32,32).addComponent(backBtn,32,32,32)).addGap(10).addComponent(tableScrollPane,200,250,Short.MAX_VALUE).addGap(10));

        statusBar.setBackground(new java.awt.Color(10,25,60));
        statusLabel.setFont(new java.awt.Font("Segoe UI",0,11)); statusLabel.setForeground(new java.awt.Color(170,185,215)); statusLabel.setText("Ready");
        javax.swing.GroupLayout sbl = new javax.swing.GroupLayout(statusBar); statusBar.setLayout(sbl);
        sbl.setHorizontalGroup(sbl.createSequentialGroup().addGap(12).addComponent(statusLabel).addContainerGap(Short.MAX_VALUE,Short.MAX_VALUE));
        sbl.setVerticalGroup(sbl.createSequentialGroup().addGap(5).addComponent(statusLabel).addGap(5));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane()); getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup().addComponent(headerPanel,0,Short.MAX_VALUE,Short.MAX_VALUE).addGroup(layout.createSequentialGroup().addGap(15).addGroup(layout.createParallelGroup().addComponent(formCard,0,Short.MAX_VALUE,Short.MAX_VALUE).addComponent(btnPanel).addComponent(tableCard,0,Short.MAX_VALUE,Short.MAX_VALUE)).addGap(15)).addComponent(statusBar,0,Short.MAX_VALUE,Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createSequentialGroup().addComponent(headerPanel,-2,-2,-2).addGap(15).addComponent(formCard,-2,-2,-2).addGap(10).addComponent(btnPanel,-2,-2,-2).addGap(10).addComponent(tableCard,0,Short.MAX_VALUE,Short.MAX_VALUE).addGap(5).addComponent(statusBar,-2,-2,-2));
        pack(); setSize(1000, 820);
    }// </editor-fold>//GEN-END:initComponents

    private void saveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveBtnActionPerformed
        if (!validateInputs()) return;
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            BookingService bs = (BookingService) r.lookup("booking-service");
            TicketService ts = (TicketService) r.lookup("ticket-service");
            Flight f = (Flight) flightCombo.getSelectedItem();
            List<Passenger> selected = new ArrayList<>(selectedPassengers);
            int seats = Integer.parseInt(seatsTxt.getText().trim());
            ETicketClass tc = (ETicketClass) classCombo.getSelectedItem();
            double multiplier = tc == ETicketClass.BUSINESS ? 1.5 : tc == ETicketClass.FIRST ? 2.0 : 1.0;
            double total = seats * f.getBaseFare() * multiplier;
            Booking b = new Booking();
            b.setBookingReference("BK-" + UUID.randomUUID().toString().substring(0,8).toUpperCase());
            b.setBookingDate(LocalDateTime.now());
            b.setSeatsReserved(seats); b.setTotalAmount(total);
            b.setStatus(EBookingStatus.CONFIRMED); b.setTicketClass(tc);
            b.setFlight(f); b.setPassengers(selected);
            Booking saved = bs.saveBooking(b);
            if (Objects.nonNull(saved)) {
                // Generate tickets
                for (int i = 0; i < selected.size(); i++) {
                    Ticket t = new Ticket();
                    t.setTicketNumber("TK-" + UUID.randomUUID().toString().substring(0,8).toUpperCase());
                    t.setSeatNumber(tc.name().charAt(0) + String.valueOf(i + 1));
                    t.setPrice(f.getBaseFare() * multiplier);
                    t.setIssueDate(java.time.LocalDate.now());
                    t.setTicketClass(tc); t.setStatus(ETicketStatus.ISSUED);
                    t.setBooking(saved); t.setPassenger(selected.get(i));
                    ts.saveTicket(t);
                }
                JOptionPane.showMessageDialog(this,"Booking confirmed! Reference: "+saved.getBookingReference(),"Success",JOptionPane.INFORMATION_MESSAGE);
                // Trigger MoMo payment
                boolean paid = PaymentDialog.show(this, saved.getBookingReference(), total);
                if (!paid) {
                    JOptionPane.showMessageDialog(this,
                        "Booking saved but payment was not completed.\nReference: " + saved.getBookingReference(),
                        "Payment Pending", JOptionPane.WARNING_MESSAGE);
                }
                clearForm(); loadTable();
            } else { JOptionPane.showMessageDialog(this,"Failed to save booking.","Error",JOptionPane.ERROR_MESSAGE); }
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }//GEN-LAST:event_saveBtnActionPerformed

    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        int row = bookingTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this,"Select a booking to update.","Validation",JOptionPane.WARNING_MESSAGE); return; }
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            BookingService bs = (BookingService) r.lookup("booking-service");
            int id = (int) tableModel.getValueAt(row, 0);
            Booking b = bs.findBookingById(id);
            if (b.getFlight() != null && b.getFlight().getDepartureTime() != null && b.getFlight().getDepartureTime().isBefore(LocalDateTime.now())) {
                JOptionPane.showMessageDialog(this,"Cannot modify a booking after the flight has departed.","Business Rule",JOptionPane.ERROR_MESSAGE); return;
            }
            b.setStatus((EBookingStatus) statusCombo.getSelectedItem());
            b.setTicketClass((ETicketClass) classCombo.getSelectedItem());
            Booking updated = bs.updateBooking(b);
            if (Objects.nonNull(updated)) { JOptionPane.showMessageDialog(this,"Booking updated successfully!","Success",JOptionPane.INFORMATION_MESSAGE); clearForm(); loadTable(); }
            else { JOptionPane.showMessageDialog(this,"Failed to update booking.","Error",JOptionPane.ERROR_MESSAGE); }
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }//GEN-LAST:event_updateBtnActionPerformed

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        int row = bookingTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this,"Select a booking to delete.","Validation",JOptionPane.WARNING_MESSAGE); return; }
        int confirm = JOptionPane.showConfirmDialog(this,"Delete this booking permanently?","Confirm Delete",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) return;
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            BookingService bs = (BookingService) r.lookup("booking-service");
            int id = (int) tableModel.getValueAt(row, 0);
            Booking b = new Booking(); b.setId(id);
            bs.deleteBooking(b);
            JOptionPane.showMessageDialog(this,"Booking deleted successfully!","Success",JOptionPane.INFORMATION_MESSAGE);
            clearForm(); loadTable();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }//GEN-LAST:event_deleteBtnActionPerformed

    private void cancelBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelBtnActionPerformed
        int row = bookingTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this,"Select a booking to cancel.","Validation",JOptionPane.WARNING_MESSAGE); return; }
        int confirm = JOptionPane.showConfirmDialog(this,"Cancel this booking? Seats will be released.","Confirm Cancellation",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) return;
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            BookingService bs = (BookingService) r.lookup("booking-service");
            int id = (int) tableModel.getValueAt(row, 0);
            Booking cancelled = bs.cancelBooking(id);
            if (Objects.nonNull(cancelled)) { JOptionPane.showMessageDialog(this,"Booking cancelled. Seats released.","Success",JOptionPane.INFORMATION_MESSAGE); clearForm(); loadTable(); }
            else { JOptionPane.showMessageDialog(this,"Failed to cancel booking.","Error",JOptionPane.ERROR_MESSAGE); }
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }//GEN-LAST:event_cancelBtnActionPerformed

    private void searchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchBtnActionPerformed
        String kw = searchTxt.getText().trim().toLowerCase();
        tableModel.setRowCount(0);
        for (Booking b : bookingList) {
            String ref = b.getBookingReference() != null ? b.getBookingReference().toLowerCase() : "";
            String fl = b.getFlight() != null ? b.getFlight().getFlightNumber().toLowerCase() : "";
            if (ref.contains(kw) || fl.contains(kw)) {
                tableModel.addRow(new Object[]{b.getId(),b.getBookingReference(),b.getFlight()!=null?b.getFlight().getFlightNumber():"",b.getSeatsReserved(),b.getTicketClass(),b.getTotalAmount(),b.getStatus(),b.getBookingDate()!=null?b.getBookingDate().toString():""});
            }
        }
        statusLabel.setText("Found "+tableModel.getRowCount()+" result(s).");
    }//GEN-LAST:event_searchBtnActionPerformed

    private void tableRowSelected() {
        int row = bookingTable.getSelectedRow();
        if (row < 0) return;
        seatsTxt.setText(String.valueOf(tableModel.getValueAt(row, 3)));
        String classVal = String.valueOf(tableModel.getValueAt(row, 4));
        for (int i=0;i<classCombo.getItemCount();i++) { if (classCombo.getItemAt(i).toString().equals(classVal)) { classCombo.setSelectedIndex(i); break; } }
        String statusVal = String.valueOf(tableModel.getValueAt(row, 6));
        for (int i=0;i<statusCombo.getItemCount();i++) { if (statusCombo.getItemAt(i).toString().equals(statusVal)) { statusCombo.setSelectedIndex(i); break; } }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backBtn;
    private javax.swing.JTable bookingTable;
    private javax.swing.JPanel btnPanel;
    private javax.swing.JButton cancelBtn;
    private javax.swing.JLabel classLabel;
    private javax.swing.JComboBox<ETicketClass> classCombo;
    private javax.swing.JButton clearBtn;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JLabel flightLabel;
    private javax.swing.JComboBox<Flight> flightCombo;
    private javax.swing.JPanel formCard;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel iconLabel;
    private javax.swing.JLabel passengerLabel;
    private javax.swing.JButton saveBtn;
    private javax.swing.JLabel searchLabel;
    private javax.swing.JButton searchBtn;
    private javax.swing.JTextField searchTxt;
    private javax.swing.JLabel seatsLabel;
    private javax.swing.JTextField seatsTxt;
    private javax.swing.JPanel statusBar;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JLabel statusLabel2;
    private javax.swing.JComboBox<EBookingStatus> statusCombo;
    private javax.swing.JLabel subTitleLabel;
    private javax.swing.JPanel tableCard;
    private javax.swing.JScrollPane tableScrollPane;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JButton updateBtn;
    // End of variables declaration//GEN-END:variables
}
