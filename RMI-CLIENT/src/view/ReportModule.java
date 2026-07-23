package view;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import service.*;

public class ReportModule extends javax.swing.JFrame {

    private final Passenger currentUser;
    private DefaultTableModel tableModel;

    public ReportModule(Passenger currentUser) {
        this.currentUser = currentUser;
        initComponents();
        setLocationRelativeTo(null);
        applyTheme();
        loadReportTypeCombo();
    }

    private void applyTheme() {
        getContentPane().setBackground(UITheme.LIGHT_BG);
        headerPanel.setBackground(UITheme.NAVY);
        titleLabel.setFont(UITheme.FONT_TITLE); titleLabel.setForeground(UITheme.GOLD);
        subTitleLabel.setFont(new java.awt.Font("Segoe UI",0,11)); subTitleLabel.setForeground(new java.awt.Color(170,185,215));
        iconLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24)); iconLabel.setForeground(UITheme.GOLD);
        controlCard.setBackground(UITheme.WHITE); tableCard.setBackground(UITheme.WHITE);
        UITheme.styleLabel(reportTypeLabel);
        UITheme.styleCombo(reportTypeCombo);
        UITheme.stylePrimary(generateBtn); UITheme.stylePrimary(exportPdfBtn);
        UITheme.styleSuccess(exportExcelBtn); UITheme.stylePrimary(exportCsvBtn); UITheme.stylePrimary(backBtn);
        UITheme.styleTable(reportTable);
        statusBar.setBackground(UITheme.NAVY);
        statusLabel.setFont(new java.awt.Font("Segoe UI",0,11)); statusLabel.setForeground(new java.awt.Color(170,185,215));
    }

    private void loadReportTypeCombo() {
        reportTypeCombo.removeAllItems();
        reportTypeCombo.addItem("Flight Occupancy Report");
        reportTypeCombo.addItem("Booking Transactions Report");
        reportTypeCombo.addItem("Passenger Manifest Report");
        reportTypeCombo.addItem("Revenue Summary Report");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        tableModel = new DefaultTableModel();

        headerPanel = new javax.swing.JPanel();
        iconLabel = new javax.swing.JLabel();
        titleLabel = new javax.swing.JLabel();
        subTitleLabel = new javax.swing.JLabel();
        controlCard = new javax.swing.JPanel();
        reportTypeLabel = new javax.swing.JLabel();
        reportTypeCombo = new javax.swing.JComboBox<>();
        generateBtn = new javax.swing.JButton();
        exportPdfBtn = new javax.swing.JButton();
        exportExcelBtn = new javax.swing.JButton();
        exportCsvBtn = new javax.swing.JButton();
        backBtn = new javax.swing.JButton();
        tableCard = new javax.swing.JPanel();
        tableScrollPane = new javax.swing.JScrollPane();
        reportTable = new javax.swing.JTable();
        statusBar = new javax.swing.JPanel();
        statusLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Reports & Export");

        headerPanel.setBackground(new java.awt.Color(10,25,60));
        iconLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24)); iconLabel.setForeground(new java.awt.Color(212,175,55)); iconLabel.setText("[RPT]");
        titleLabel.setFont(new java.awt.Font("Segoe UI",1,20)); titleLabel.setForeground(new java.awt.Color(212,175,55)); titleLabel.setText("REPORTS & DATA EXPORT");
        subTitleLabel.setFont(new java.awt.Font("Segoe UI",0,11)); subTitleLabel.setForeground(new java.awt.Color(170,185,215)); subTitleLabel.setText("Generate and export reports to PDF, Excel, and CSV");

        javax.swing.GroupLayout hpl = new javax.swing.GroupLayout(headerPanel); headerPanel.setLayout(hpl);
        hpl.setHorizontalGroup(hpl.createSequentialGroup().addGap(20).addComponent(iconLabel).addGap(12).addGroup(hpl.createParallelGroup().addComponent(titleLabel).addComponent(subTitleLabel)).addContainerGap(Short.MAX_VALUE,Short.MAX_VALUE));
        hpl.setVerticalGroup(hpl.createSequentialGroup().addGap(12).addGroup(hpl.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(iconLabel).addGroup(hpl.createSequentialGroup().addComponent(titleLabel).addGap(3).addComponent(subTitleLabel))).addGap(12));

        controlCard.setBackground(java.awt.Color.WHITE);
        controlCard.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(10,25,60),1,true)," Report Controls ", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Segoe UI",1,12), new java.awt.Color(10,25,60)));

        reportTypeLabel.setText("Report Type:");
        generateBtn.setText("GENERATE"); exportPdfBtn.setText("EXPORT PDF");
        exportExcelBtn.setText("EXPORT EXCEL"); exportCsvBtn.setText("EXPORT CSV"); backBtn.setText("BACK");

        generateBtn.addActionListener(e -> generateBtnActionPerformed(e));
        exportPdfBtn.addActionListener(e -> exportPdfBtnActionPerformed(e));
        exportExcelBtn.addActionListener(e -> exportExcelBtnActionPerformed(e));
        exportCsvBtn.addActionListener(e -> exportCsvBtnActionPerformed(e));
        backBtn.addActionListener(e -> { new DashboardForm(currentUser).setVisible(true); dispose(); });

        javax.swing.GroupLayout ccl = new javax.swing.GroupLayout(controlCard); controlCard.setLayout(ccl);
        ccl.setHorizontalGroup(ccl.createSequentialGroup().addGap(15)
            .addComponent(reportTypeLabel).addGap(10).addComponent(reportTypeCombo,250,250,250).addGap(15)
            .addComponent(generateBtn).addGap(8).addComponent(exportPdfBtn).addGap(8)
            .addComponent(exportExcelBtn).addGap(8).addComponent(exportCsvBtn)
            .addGap(20,20,Short.MAX_VALUE).addComponent(backBtn).addGap(15));
        ccl.setVerticalGroup(ccl.createSequentialGroup().addGap(15)
            .addGroup(ccl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(reportTypeLabel).addComponent(reportTypeCombo,32,32,32)
                .addComponent(generateBtn,36,36,36).addComponent(exportPdfBtn,36,36,36)
                .addComponent(exportExcelBtn,36,36,36).addComponent(exportCsvBtn,36,36,36).addComponent(backBtn,36,36,36))
            .addGap(15));

        tableCard.setBackground(java.awt.Color.WHITE);
        tableCard.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(10,25,60),1,true)," Report Results ", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Segoe UI",1,12), new java.awt.Color(10,25,60)));

        reportTable.setModel(tableModel);
        tableScrollPane.setViewportView(reportTable);

        javax.swing.GroupLayout tcl = new javax.swing.GroupLayout(tableCard); tableCard.setLayout(tcl);
        tcl.setHorizontalGroup(tcl.createSequentialGroup().addGap(10).addComponent(tableScrollPane,0,800,Short.MAX_VALUE).addGap(10));
        tcl.setVerticalGroup(tcl.createSequentialGroup().addGap(10).addComponent(tableScrollPane,300,400,Short.MAX_VALUE).addGap(10));

        statusBar.setBackground(new java.awt.Color(10,25,60));
        statusLabel.setFont(new java.awt.Font("Segoe UI",0,11)); statusLabel.setForeground(new java.awt.Color(170,185,215)); statusLabel.setText("Select a report type and click Generate");
        javax.swing.GroupLayout sbl = new javax.swing.GroupLayout(statusBar); statusBar.setLayout(sbl);
        sbl.setHorizontalGroup(sbl.createSequentialGroup().addGap(12).addComponent(statusLabel).addContainerGap(Short.MAX_VALUE,Short.MAX_VALUE));
        sbl.setVerticalGroup(sbl.createSequentialGroup().addGap(5).addComponent(statusLabel).addGap(5));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane()); getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup().addComponent(headerPanel,0,Short.MAX_VALUE,Short.MAX_VALUE).addGroup(layout.createSequentialGroup().addGap(15).addGroup(layout.createParallelGroup().addComponent(controlCard,0,Short.MAX_VALUE,Short.MAX_VALUE).addComponent(tableCard,0,Short.MAX_VALUE,Short.MAX_VALUE)).addGap(15)).addComponent(statusBar,0,Short.MAX_VALUE,Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createSequentialGroup().addComponent(headerPanel,-2,-2,-2).addGap(15).addComponent(controlCard,-2,-2,-2).addGap(10).addComponent(tableCard,0,Short.MAX_VALUE,Short.MAX_VALUE).addGap(5).addComponent(statusBar,-2,-2,-2));
        pack(); setSize(1050, 650);
    }// </editor-fold>//GEN-END:initComponents

    private void generateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_generateBtnActionPerformed
        String type = (String) reportTypeCombo.getSelectedItem();
        tableModel.setRowCount(0);
        tableModel.setColumnCount(0);
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            if ("Flight Occupancy Report".equals(type)) {
                FlightService fs = (FlightService) r.lookup("flight-service");
                List<Flight> flights = fs.findAllFlights();
                tableModel.addColumn("Flight No"); tableModel.addColumn("Route"); tableModel.addColumn("Total Seats"); tableModel.addColumn("Available Seats"); tableModel.addColumn("Booked Seats"); tableModel.addColumn("Occupancy %");
                for (Flight f : flights) {
                    int booked = f.getTotalSeats() - f.getAvailableSeats();
                    double occ = f.getTotalSeats() > 0 ? (booked * 100.0 / f.getTotalSeats()) : 0;
                    tableModel.addRow(new Object[]{f.getFlightNumber(), f.getRoute()!=null?f.getRoute().toString():"", f.getTotalSeats(), f.getAvailableSeats(), booked, String.format("%.1f%%", occ)});
                }
            } else if ("Booking Transactions Report".equals(type)) {
                BookingService bs = (BookingService) r.lookup("booking-service");
                List<Booking> bookings = bs.findAllBookings();
                tableModel.addColumn("Reference"); tableModel.addColumn("Flight"); tableModel.addColumn("Seats"); tableModel.addColumn("Class"); tableModel.addColumn("Amount (USD)"); tableModel.addColumn("Status"); tableModel.addColumn("Date");
                for (Booking b : bookings) {
                    tableModel.addRow(new Object[]{b.getBookingReference(), b.getFlight()!=null?b.getFlight().getFlightNumber():"", b.getSeatsReserved(), b.getTicketClass(), String.format("%.2f", b.getTotalAmount()), b.getStatus(), b.getBookingDate()!=null?b.getBookingDate().toString():""});
                }
            } else if ("Passenger Manifest Report".equals(type)) {
                TicketService ts = (TicketService) r.lookup("ticket-service");
                List<Ticket> tickets = ts.findAllTickets();
                tableModel.addColumn("Ticket No"); tableModel.addColumn("Passenger"); tableModel.addColumn("Flight"); tableModel.addColumn("Seat"); tableModel.addColumn("Class"); tableModel.addColumn("Status");
                for (Ticket t : tickets) {
                    tableModel.addRow(new Object[]{t.getTicketNumber(), t.getPassenger()!=null?t.getPassenger().getFullName():"", t.getBooking()!=null&&t.getBooking().getFlight()!=null?t.getBooking().getFlight().getFlightNumber():"", t.getSeatNumber(), t.getTicketClass(), t.getStatus()});
                }
            } else if ("Revenue Summary Report".equals(type)) {
                BookingService bs = (BookingService) r.lookup("booking-service");
                List<Booking> bookings = bs.findAllBookings();
                tableModel.addColumn("Route"); tableModel.addColumn("Total Bookings"); tableModel.addColumn("Total Revenue (USD)");
                java.util.Map<String,double[]> map = new java.util.LinkedHashMap<>();
                for (Booking b : bookings) {
                    if (b.getStatus()==EBookingStatus.CONFIRMED||b.getStatus()==EBookingStatus.CHECKED_IN) {
                        String key = b.getFlight()!=null&&b.getFlight().getRoute()!=null?b.getFlight().getRoute().toString():"Unknown";
                        map.computeIfAbsent(key, k -> new double[]{0,0});
                        map.get(key)[0]++; map.get(key)[1]+=b.getTotalAmount();
                    }
                }
                for (java.util.Map.Entry<String,double[]> e : map.entrySet()) {
                    tableModel.addRow(new Object[]{e.getKey(), (int)e.getValue()[0], String.format("%.2f", e.getValue()[1])});
                }
            }
            UITheme.styleTable(reportTable);
            statusLabel.setText(type+" generated. "+tableModel.getRowCount()+" records.");
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Failed to generate report: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }//GEN-LAST:event_generateBtnActionPerformed

    private void exportPdfBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exportPdfBtnActionPerformed
        if (tableModel.getRowCount() == 0) { JOptionPane.showMessageDialog(this,"Generate a report first.","Validation",JOptionPane.WARNING_MESSAGE); return; }
        JFileChooser fc = new JFileChooser(); fc.setSelectedFile(new File("report.pdf"));
        if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        try {
            Document doc = new Document(PageSize.A4.rotate());
            PdfWriter.getInstance(doc, new FileOutputStream(fc.getSelectedFile()));
            doc.open();
            doc.add(new Paragraph((String)reportTypeCombo.getSelectedItem(), new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 16, com.itextpdf.text.Font.BOLD)));
            doc.add(new Paragraph("Generated: " + java.time.LocalDateTime.now().toString()));
            doc.add(Chunk.NEWLINE);
            PdfPTable table = new PdfPTable(tableModel.getColumnCount());
            table.setWidthPercentage(100);
            for (int i=0;i<tableModel.getColumnCount();i++) {
                PdfPCell cell = new PdfPCell(new Phrase(tableModel.getColumnName(i), new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA,10,com.itextpdf.text.Font.BOLD)));
                cell.setBackgroundColor(new BaseColor(10,25,60)); cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                com.itextpdf.text.Font f = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA,10,com.itextpdf.text.Font.BOLD,BaseColor.WHITE);
                cell.setPhrase(new Phrase(tableModel.getColumnName(i),f));
                table.addCell(cell);
            }
            for (int row=0;row<tableModel.getRowCount();row++) {
                for (int col=0;col<tableModel.getColumnCount();col++) {
                    Object val = tableModel.getValueAt(row,col);
                    table.addCell(val!=null?val.toString():"");
                }
            }
            doc.add(table); doc.close();
            JOptionPane.showMessageDialog(this,"PDF exported successfully to:\n"+fc.getSelectedFile().getAbsolutePath(),"Success",JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"PDF export failed: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }//GEN-LAST:event_exportPdfBtnActionPerformed

    private void exportExcelBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exportExcelBtnActionPerformed
        if (tableModel.getRowCount() == 0) { JOptionPane.showMessageDialog(this,"Generate a report first.","Validation",JOptionPane.WARNING_MESSAGE); return; }
        JFileChooser fc = new JFileChooser(); fc.setSelectedFile(new File("report.xlsx"));
        if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        try (Workbook wb = new XSSFWorkbook()) {
            Sheet sheet = wb.createSheet((String)reportTypeCombo.getSelectedItem());
            CellStyle headerStyle = wb.createCellStyle();
            Font hf = wb.createFont(); hf.setBold(true); hf.setColor(IndexedColors.WHITE.getIndex());
            headerStyle.setFont(hf); headerStyle.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            Row hRow = sheet.createRow(0);
            for (int i=0;i<tableModel.getColumnCount();i++) {
                Cell cell = hRow.createCell(i); cell.setCellValue(tableModel.getColumnName(i)); cell.setCellStyle(headerStyle);
            }
            for (int row=0;row<tableModel.getRowCount();row++) {
                Row r = sheet.createRow(row+1);
                for (int col=0;col<tableModel.getColumnCount();col++) {
                    Object val = tableModel.getValueAt(row,col);
                    r.createCell(col).setCellValue(val!=null?val.toString():"");
                }
            }
            for (int i=0;i<tableModel.getColumnCount();i++) sheet.autoSizeColumn(i);
            try (FileOutputStream fos = new FileOutputStream(fc.getSelectedFile())) { wb.write(fos); }
            JOptionPane.showMessageDialog(this,"Excel exported successfully to:\n"+fc.getSelectedFile().getAbsolutePath(),"Success",JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Excel export failed: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }//GEN-LAST:event_exportExcelBtnActionPerformed

    private void exportCsvBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exportCsvBtnActionPerformed
        if (tableModel.getRowCount() == 0) { JOptionPane.showMessageDialog(this,"Generate a report first.","Validation",JOptionPane.WARNING_MESSAGE); return; }
        JFileChooser fc = new JFileChooser(); fc.setSelectedFile(new File("report.csv"));
        if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        try (PrintWriter pw = new PrintWriter(new FileWriter(fc.getSelectedFile()))) {
            StringBuilder sb = new StringBuilder();
            for (int i=0;i<tableModel.getColumnCount();i++) { if(i>0)sb.append(","); sb.append("\"").append(tableModel.getColumnName(i)).append("\""); }
            pw.println(sb.toString());
            for (int row=0;row<tableModel.getRowCount();row++) {
                sb = new StringBuilder();
                for (int col=0;col<tableModel.getColumnCount();col++) {
                    if(col>0)sb.append(",");
                    Object val = tableModel.getValueAt(row,col);
                    sb.append("\"").append(val!=null?val.toString().replace("\"","\"\""):"").append("\"");
                }
                pw.println(sb.toString());
            }
            JOptionPane.showMessageDialog(this,"CSV exported successfully to:\n"+fc.getSelectedFile().getAbsolutePath(),"Success",JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"CSV export failed: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }//GEN-LAST:event_exportCsvBtnActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backBtn;
    private javax.swing.JPanel controlCard;
    private javax.swing.JButton exportCsvBtn;
    private javax.swing.JButton exportExcelBtn;
    private javax.swing.JButton exportPdfBtn;
    private javax.swing.JButton generateBtn;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel iconLabel;
    private javax.swing.JTable reportTable;
    private javax.swing.JLabel reportTypeLabel;
    private javax.swing.JComboBox<String> reportTypeCombo;
    private javax.swing.JPanel statusBar;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JLabel subTitleLabel;
    private javax.swing.JPanel tableCard;
    private javax.swing.JScrollPane tableScrollPane;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
