package view;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;
import java.util.Objects;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.*;
import service.*;

public class TicketModule extends javax.swing.JFrame {

    private final Passenger currentUser;
    private DefaultTableModel tableModel;
    private List<Ticket> ticketList;

    public TicketModule(Passenger currentUser) {
        this.currentUser = currentUser;
        initComponents();
        setLocationRelativeTo(null);
        applyTheme();
        loadTable();
        applyLanguage();
    }

    private void applyLanguage() {
        titleLabel.setText(LanguageManager.get("ticket.title"));
        subTitleLabel.setText(LanguageManager.get("ticket.subtitle"));
        searchLabel.setText(LanguageManager.get("ticket.search"));
        searchBtn.setText(LanguageManager.get("btn.search"));
        checkInBtn.setText(LanguageManager.get("ticket.checkin"));
        voidBtn.setText(LanguageManager.get("ticket.void"));
        refreshBtn.setText(LanguageManager.get("btn.refresh"));
        printBtn.setText(LanguageManager.get("ticket.print"));
        backBtn.setText(LanguageManager.get("btn.back"));
    }

    private void applyTheme() {
        getContentPane().setBackground(UITheme.LIGHT_BG);
        headerPanel.setBackground(UITheme.NAVY);
        titleLabel.setFont(UITheme.FONT_TITLE); titleLabel.setForeground(UITheme.GOLD);
        subTitleLabel.setFont(new java.awt.Font("Segoe UI",0,11)); subTitleLabel.setForeground(new java.awt.Color(170,185,215));
        iconLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24)); iconLabel.setForeground(UITheme.GOLD);
        tableCard.setBackground(UITheme.WHITE);
        UITheme.styleLabel(searchLabel);
        UITheme.styleField(searchTxt);
        UITheme.stylePrimary(searchBtn); UITheme.stylePrimary(checkInBtn);
        UITheme.styleDanger(voidBtn); UITheme.stylePrimary(refreshBtn); UITheme.stylePrimary(backBtn);
        UITheme.styleTable(ticketTable);
        statusBar.setBackground(UITheme.NAVY);
        statusLabel.setFont(new java.awt.Font("Segoe UI",0,11)); statusLabel.setForeground(new java.awt.Color(170,185,215));
    }

    private void loadTable() {
        try {
            tableModel.setRowCount(0);
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            TicketService ts = (TicketService) r.lookup("ticket-service");
            ticketList = ts.findAllTickets();
            for (Ticket t : ticketList) {
                // passengers only see their own tickets
                if (currentUser.getRole() == model.ERole.PASSENGER &&
                    (t.getPassenger() == null || t.getPassenger().getId() != currentUser.getId())) continue;
                tableModel.addRow(new Object[]{t.getId(), t.getTicketNumber(),
                    t.getPassenger() != null ? t.getPassenger().getFullName() : "",
                    t.getBooking() != null ? t.getBooking().getBookingReference() : "",
                    t.getSeatNumber(), t.getTicketClass(), t.getPrice(), t.getStatus(), t.getIssueDate()});
            }
            statusLabel.setText("Loaded "+tableModel.getRowCount()+" ticket(s).");
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Failed to load tickets: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{"ID","Ticket No","Passenger","Booking Ref","Seat","Class","Price","Status","Issue Date"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        headerPanel = new javax.swing.JPanel();
        iconLabel = new javax.swing.JLabel();
        titleLabel = new javax.swing.JLabel();
        subTitleLabel = new javax.swing.JLabel();
        tableCard = new javax.swing.JPanel();
        searchLabel = new javax.swing.JLabel();
        searchTxt = new javax.swing.JTextField();
        searchBtn = new javax.swing.JButton();
        checkInBtn = new javax.swing.JButton();
        voidBtn = new javax.swing.JButton();
        refreshBtn = new javax.swing.JButton();
        backBtn = new javax.swing.JButton();
        tableScrollPane = new javax.swing.JScrollPane();
        ticketTable = new javax.swing.JTable();
        statusBar = new javax.swing.JPanel();
        statusLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Ticket Management");

        headerPanel.setBackground(new java.awt.Color(10,25,60));
        iconLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24)); iconLabel.setForeground(new java.awt.Color(212,175,55)); iconLabel.setText("");
        titleLabel.setFont(new java.awt.Font("Segoe UI",1,20)); titleLabel.setForeground(new java.awt.Color(212,175,55)); titleLabel.setText("TICKET MANAGEMENT");
        subTitleLabel.setFont(new java.awt.Font("Segoe UI",0,11)); subTitleLabel.setForeground(new java.awt.Color(170,185,215)); subTitleLabel.setText("View, check-in and void passenger tickets");

        javax.swing.GroupLayout hpl = new javax.swing.GroupLayout(headerPanel); headerPanel.setLayout(hpl);
        hpl.setHorizontalGroup(hpl.createSequentialGroup().addGap(20).addComponent(iconLabel).addGap(12).addGroup(hpl.createParallelGroup().addComponent(titleLabel).addComponent(subTitleLabel)).addContainerGap(Short.MAX_VALUE,Short.MAX_VALUE));
        hpl.setVerticalGroup(hpl.createSequentialGroup().addGap(12).addGroup(hpl.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(iconLabel).addGroup(hpl.createSequentialGroup().addComponent(titleLabel).addGap(3).addComponent(subTitleLabel))).addGap(12));

        tableCard.setBackground(java.awt.Color.WHITE);
        tableCard.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(10,25,60),1,true)," Ticket Records ", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Segoe UI",1,12), new java.awt.Color(10,25,60)));

        searchLabel.setText("Search by Ticket No / Passenger:");
        searchBtn.setText("SEARCH"); checkInBtn.setText("CHECK-IN"); voidBtn.setText("VOID TICKET");
        refreshBtn.setText("REFRESH"); printBtn = new javax.swing.JButton("PRINT TICKET"); backBtn.setText("BACK");

        searchBtn.addActionListener(e -> searchBtnActionPerformed(e));
        checkInBtn.addActionListener(e -> checkInBtnActionPerformed(e));
        voidBtn.addActionListener(e -> voidBtnActionPerformed(e));
        refreshBtn.addActionListener(e -> loadTable());
        printBtn.addActionListener(e -> printTicketActionPerformed());
        backBtn.addActionListener(e -> { new DashboardForm(currentUser).setVisible(true); dispose(); });
        UITheme.stylePrimary(printBtn);

        ticketTable.setModel(tableModel);
        ticketTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tableScrollPane.setViewportView(ticketTable);

        javax.swing.GroupLayout tcl = new javax.swing.GroupLayout(tableCard); tableCard.setLayout(tcl);
        tcl.setHorizontalGroup(tcl.createSequentialGroup().addGap(10).addGroup(tcl.createParallelGroup()
            .addGroup(tcl.createSequentialGroup().addComponent(searchLabel).addGap(8).addComponent(searchTxt,180,180,180).addGap(8).addComponent(searchBtn).addGap(8).addComponent(checkInBtn).addGap(8).addComponent(voidBtn).addGap(8).addComponent(refreshBtn).addGap(8).addComponent(printBtn).addGap(20,20,Short.MAX_VALUE).addComponent(backBtn))
            .addComponent(tableScrollPane,0,800,Short.MAX_VALUE)).addGap(10));
        tcl.setVerticalGroup(tcl.createSequentialGroup().addGap(10)
            .addGroup(tcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(searchLabel).addComponent(searchTxt,32,32,32).addComponent(searchBtn,32,32,32).addComponent(checkInBtn,32,32,32).addComponent(voidBtn,32,32,32).addComponent(refreshBtn,32,32,32).addComponent(printBtn,32,32,32).addComponent(backBtn,32,32,32))
            .addGap(10).addComponent(tableScrollPane,300,400,Short.MAX_VALUE).addGap(10));

        statusBar.setBackground(new java.awt.Color(10,25,60));
        statusLabel.setFont(new java.awt.Font("Segoe UI",0,11)); statusLabel.setForeground(new java.awt.Color(170,185,215)); statusLabel.setText("Ready");
        javax.swing.GroupLayout sbl = new javax.swing.GroupLayout(statusBar); statusBar.setLayout(sbl);
        sbl.setHorizontalGroup(sbl.createSequentialGroup().addGap(12).addComponent(statusLabel).addContainerGap(Short.MAX_VALUE,Short.MAX_VALUE));
        sbl.setVerticalGroup(sbl.createSequentialGroup().addGap(5).addComponent(statusLabel).addGap(5));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane()); getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup().addComponent(headerPanel,0,Short.MAX_VALUE,Short.MAX_VALUE).addGroup(layout.createSequentialGroup().addGap(15).addComponent(tableCard,0,Short.MAX_VALUE,Short.MAX_VALUE).addGap(15)).addComponent(statusBar,0,Short.MAX_VALUE,Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createSequentialGroup().addComponent(headerPanel,-2,-2,-2).addGap(15).addComponent(tableCard,0,Short.MAX_VALUE,Short.MAX_VALUE).addGap(5).addComponent(statusBar,-2,-2,-2));
        pack(); setSize(1000, 600);
    }// </editor-fold>//GEN-END:initComponents

    private void printTicketActionPerformed() {
        int row = ticketTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this,"Select a ticket to print.","Validation",JOptionPane.WARNING_MESSAGE); return; }
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            TicketService ts = (TicketService) r.lookup("ticket-service");
            int id = (int) tableModel.getValueAt(row, 0);
            Ticket t = ts.findTicketById(id);
            TicketPrintView.show(this, t);
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }

    private void searchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchBtnActionPerformed
        String kw = searchTxt.getText().trim().toLowerCase();
        tableModel.setRowCount(0);
        for (Ticket t : ticketList) {
            String tn = t.getTicketNumber() != null ? t.getTicketNumber().toLowerCase() : "";
            String pn = t.getPassenger() != null ? t.getPassenger().getFullName().toLowerCase() : "";
            if (tn.contains(kw) || pn.contains(kw)) {
                tableModel.addRow(new Object[]{t.getId(),t.getTicketNumber(),t.getPassenger()!=null?t.getPassenger().getFullName():"",t.getBooking()!=null?t.getBooking().getBookingReference():"",t.getSeatNumber(),t.getTicketClass(),t.getPrice(),t.getStatus(),t.getIssueDate()});
            }
        }
        statusLabel.setText("Found "+tableModel.getRowCount()+" result(s).");
    }//GEN-LAST:event_searchBtnActionPerformed

    private void checkInBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkInBtnActionPerformed
        int row = ticketTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this,"Select a ticket to check in.","Validation",JOptionPane.WARNING_MESSAGE); return; }
        String status = String.valueOf(tableModel.getValueAt(row, 7));
        if (!status.equals("ISSUED")) { JOptionPane.showMessageDialog(this,"Only ISSUED tickets can be checked in.","Business Rule",JOptionPane.WARNING_MESSAGE); return; }
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            TicketService ts = (TicketService) r.lookup("ticket-service");
            int id = (int) tableModel.getValueAt(row, 0);
            Ticket t = ts.findTicketById(id);
            if (t.getBooking() != null && (t.getBooking().getStatus() == EBookingStatus.CANCELLED || t.getBooking().getStatus() == EBookingStatus.PENDING)) {
                JOptionPane.showMessageDialog(this,"Cannot check in: booking is "+t.getBooking().getStatus(),"Business Rule",JOptionPane.ERROR_MESSAGE); return;
            }
            t.setStatus(ETicketStatus.CHECKED_IN);
            Ticket updated = ts.updateTicket(t);
            if (Objects.nonNull(updated)) { JOptionPane.showMessageDialog(this,"Ticket checked in successfully!","Success",JOptionPane.INFORMATION_MESSAGE); loadTable(); }
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }//GEN-LAST:event_checkInBtnActionPerformed

    private void voidBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_voidBtnActionPerformed
        int row = ticketTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this,"Select a ticket to void.","Validation",JOptionPane.WARNING_MESSAGE); return; }
        int confirm = JOptionPane.showConfirmDialog(this,"Void this ticket? This action cannot be undone.","Confirm Void",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) return;
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            TicketService ts = (TicketService) r.lookup("ticket-service");
            int id = (int) tableModel.getValueAt(row, 0);
            Ticket t = ts.findTicketById(id);
            t.setStatus(ETicketStatus.VOIDED);
            Ticket updated = ts.updateTicket(t);
            if (Objects.nonNull(updated)) { JOptionPane.showMessageDialog(this,"Ticket voided successfully!","Success",JOptionPane.INFORMATION_MESSAGE); loadTable(); }
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }//GEN-LAST:event_voidBtnActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backBtn;
    private javax.swing.JButton checkInBtn;
    private javax.swing.JButton printBtn;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel iconLabel;
    private javax.swing.JLabel searchLabel;
    private javax.swing.JButton searchBtn;
    private javax.swing.JTextField searchTxt;
    private javax.swing.JPanel statusBar;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JLabel subTitleLabel;
    private javax.swing.JPanel tableCard;
    private javax.swing.JScrollPane tableScrollPane;
    private javax.swing.JTable ticketTable;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JButton voidBtn;
    private javax.swing.JButton refreshBtn;
    // End of variables declaration//GEN-END:variables
}
