package view;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;
import java.util.Objects;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.*;
import service.*;

public class RouteModule extends javax.swing.JFrame {

    private final Passenger currentUser;
    private DefaultTableModel tableModel;
    private List<Route> routeList;

    public RouteModule(Passenger currentUser) {
        this.currentUser = currentUser;
        initComponents();
        setLocationRelativeTo(null);
        applyTheme();
        loadTable();
        applyLanguage();
    }

    private void applyLanguage() {
        titleLabel.setText(LanguageManager.get("route.title"));
        subTitleLabel.setText(LanguageManager.get("route.subtitle"));
        originLabel.setText(LanguageManager.get("route.origin"));
        destLabel.setText(LanguageManager.get("route.dest"));
        distLabel.setText(LanguageManager.get("route.distance"));
        durationLabel.setText(LanguageManager.get("route.duration"));
        multiplierLabel.setText(LanguageManager.get("route.multiplier"));
        searchLabel.setText(LanguageManager.get("route.search"));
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
        titleLabel.setFont(UITheme.FONT_TITLE); titleLabel.setForeground(UITheme.GOLD);
        subTitleLabel.setFont(new java.awt.Font("Segoe UI",0,11)); subTitleLabel.setForeground(new java.awt.Color(170,185,215));
        iconLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24)); iconLabel.setForeground(UITheme.GOLD);
        formCard.setBackground(UITheme.WHITE); tableCard.setBackground(UITheme.WHITE);
        UITheme.styleLabel(originLabel); UITheme.styleLabel(destLabel); UITheme.styleLabel(distLabel);
        UITheme.styleLabel(durationLabel); UITheme.styleLabel(multiplierLabel); UITheme.styleLabel(searchLabel);
        UITheme.styleField(originTxt); UITheme.styleField(destTxt); UITheme.styleField(distTxt);
        UITheme.styleField(durationTxt); UITheme.styleField(multiplierTxt); UITheme.styleField(searchTxt);
        UITheme.stylePrimary(saveBtn); UITheme.stylePrimary(updateBtn);
        UITheme.styleDanger(deleteBtn); UITheme.stylePrimary(clearBtn);
        UITheme.stylePrimary(searchBtn); UITheme.stylePrimary(backBtn);
        UITheme.styleTable(routeTable);
        statusBar.setBackground(UITheme.NAVY);
        statusLabel.setFont(new java.awt.Font("Segoe UI",0,11)); statusLabel.setForeground(new java.awt.Color(170,185,215));
    }

    private void loadTable() {
        try {
            tableModel.setRowCount(0);
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            RouteService rs = (RouteService) r.lookup("route-service");
            routeList = rs.findAllRoutes();
            for (Route route : routeList) {
                tableModel.addRow(new Object[]{route.getId(), route.getOriginCode(), route.getDestinationCode(), route.getDistanceKm(), route.getDurationMinutes(), route.getFareMultiplier()});
            }
            statusLabel.setText("Loaded "+routeList.size()+" routes.");
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Failed to load routes: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }

    private boolean validateInputs() {
        if (originTxt.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(this,"Origin airport code is required.","Validation",JOptionPane.WARNING_MESSAGE); return false; }
        if (destTxt.getText().trim().isEmpty()) { JOptionPane.showMessageDialog(this,"Destination airport code is required.","Validation",JOptionPane.WARNING_MESSAGE); return false; }
        if (originTxt.getText().trim().equalsIgnoreCase(destTxt.getText().trim())) { JOptionPane.showMessageDialog(this,"Origin and destination must be different airports.","Business Rule",JOptionPane.WARNING_MESSAGE); return false; }
        try { double d = Double.parseDouble(distTxt.getText().trim()); if (d <= 0) throw new NumberFormatException(); } catch (NumberFormatException e) { JOptionPane.showMessageDialog(this,"Distance must be a positive number.","Validation",JOptionPane.WARNING_MESSAGE); return false; }
        try { int d = Integer.parseInt(durationTxt.getText().trim()); if (d <= 0) throw new NumberFormatException(); } catch (NumberFormatException e) { JOptionPane.showMessageDialog(this,"Duration must be a positive integer (minutes).","Validation",JOptionPane.WARNING_MESSAGE); return false; }
        try { double m = Double.parseDouble(multiplierTxt.getText().trim()); if (m <= 0) throw new NumberFormatException(); } catch (NumberFormatException e) { JOptionPane.showMessageDialog(this,"Fare multiplier must be a positive number.","Validation",JOptionPane.WARNING_MESSAGE); return false; }
        return true;
    }

    private Route buildRoute() {
        Route route = new Route();
        route.setOriginCode(originTxt.getText().trim().toUpperCase());
        route.setDestinationCode(destTxt.getText().trim().toUpperCase());
        route.setDistanceKm(Double.parseDouble(distTxt.getText().trim()));
        route.setDurationMinutes(Integer.parseInt(durationTxt.getText().trim()));
        route.setFareMultiplier(Double.parseDouble(multiplierTxt.getText().trim()));
        return route;
    }

    private void clearForm() {
        originTxt.setText(""); destTxt.setText(""); distTxt.setText("");
        durationTxt.setText(""); multiplierTxt.setText(""); searchTxt.setText("");
        routeTable.clearSelection();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[]{"ID","Origin","Destination","Distance (km)","Duration (min)","Fare Multiplier"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        headerPanel = new javax.swing.JPanel();
        iconLabel = new javax.swing.JLabel();
        titleLabel = new javax.swing.JLabel();
        subTitleLabel = new javax.swing.JLabel();
        formCard = new javax.swing.JPanel();
        originLabel = new javax.swing.JLabel();
        originTxt = new javax.swing.JTextField();
        destLabel = new javax.swing.JLabel();
        destTxt = new javax.swing.JTextField();
        distLabel = new javax.swing.JLabel();
        distTxt = new javax.swing.JTextField();
        durationLabel = new javax.swing.JLabel();
        durationTxt = new javax.swing.JTextField();
        multiplierLabel = new javax.swing.JLabel();
        multiplierTxt = new javax.swing.JTextField();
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
        routeTable = new javax.swing.JTable();
        statusBar = new javax.swing.JPanel();
        statusLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Route Management");

        headerPanel.setBackground(new java.awt.Color(10,25,60));
        iconLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24)); iconLabel.setForeground(new java.awt.Color(212,175,55)); iconLabel.setText("");
        titleLabel.setFont(new java.awt.Font("Segoe UI",1,20)); titleLabel.setForeground(new java.awt.Color(212,175,55)); titleLabel.setText("ROUTE MANAGEMENT");
        subTitleLabel.setFont(new java.awt.Font("Segoe UI",0,11)); subTitleLabel.setForeground(new java.awt.Color(170,185,215)); subTitleLabel.setText("Define and manage airline routes (Admin only)");

        javax.swing.GroupLayout hpl = new javax.swing.GroupLayout(headerPanel); headerPanel.setLayout(hpl);
        hpl.setHorizontalGroup(hpl.createSequentialGroup().addGap(20).addComponent(iconLabel).addGap(12).addGroup(hpl.createParallelGroup().addComponent(titleLabel).addComponent(subTitleLabel)).addContainerGap(Short.MAX_VALUE,Short.MAX_VALUE));
        hpl.setVerticalGroup(hpl.createSequentialGroup().addGap(12).addGroup(hpl.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER).addComponent(iconLabel).addGroup(hpl.createSequentialGroup().addComponent(titleLabel).addGap(3).addComponent(subTitleLabel))).addGap(12));

        formCard.setBackground(java.awt.Color.WHITE);
        formCard.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(10,25,60),1,true)," Route Details ", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Segoe UI",1,12), new java.awt.Color(10,25,60)));

        originLabel.setText("Origin Airport Code *"); destLabel.setText("Destination Airport Code *");
        distLabel.setText("Distance (km) *"); durationLabel.setText("Duration (minutes) *"); multiplierLabel.setText("Fare Multiplier *");

        javax.swing.GroupLayout fcl = new javax.swing.GroupLayout(formCard); formCard.setLayout(fcl);
        fcl.setHorizontalGroup(fcl.createSequentialGroup().addGap(15)
            .addGroup(fcl.createParallelGroup().addComponent(originLabel).addComponent(originTxt,180,180,180).addComponent(distLabel).addComponent(distTxt,180,180,180).addComponent(multiplierLabel).addComponent(multiplierTxt,180,180,180))
            .addGap(20)
            .addGroup(fcl.createParallelGroup().addComponent(destLabel).addComponent(destTxt,180,180,180).addComponent(durationLabel).addComponent(durationTxt,180,180,180))
            .addGap(15));
        fcl.setVerticalGroup(fcl.createSequentialGroup().addGap(10)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(originLabel).addComponent(destLabel)).addGap(4)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(originTxt,32,32,32).addComponent(destTxt,32,32,32)).addGap(10)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(distLabel).addComponent(durationLabel)).addGap(4)
            .addGroup(fcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(distTxt,32,32,32).addComponent(durationTxt,32,32,32)).addGap(10)
            .addComponent(multiplierLabel).addGap(4).addComponent(multiplierTxt,32,32,32).addGap(10));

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
        tableCard.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(10,25,60),1,true)," Route Records ", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Segoe UI",1,12), new java.awt.Color(10,25,60)));
        searchLabel.setText("Search by Origin / Destination:");
        searchBtn.setText("SEARCH"); backBtn.setText("BACK");
        searchBtn.addActionListener(e -> searchBtnActionPerformed(e));
        backBtn.addActionListener(e -> { new DashboardForm(currentUser).setVisible(true); dispose(); });

        routeTable.setModel(tableModel);
        routeTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        routeTable.getSelectionModel().addListSelectionListener(e -> tableRowSelected());
        tableScrollPane.setViewportView(routeTable);

        javax.swing.GroupLayout tcl = new javax.swing.GroupLayout(tableCard); tableCard.setLayout(tcl);
        tcl.setHorizontalGroup(tcl.createSequentialGroup().addGap(10).addGroup(tcl.createParallelGroup().addGroup(tcl.createSequentialGroup().addComponent(searchLabel).addGap(8).addComponent(searchTxt,200,200,200).addGap(8).addComponent(searchBtn).addGap(20,20,Short.MAX_VALUE).addComponent(backBtn)).addComponent(tableScrollPane,0,600,Short.MAX_VALUE)).addGap(10));
        tcl.setVerticalGroup(tcl.createSequentialGroup().addGap(10).addGroup(tcl.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(searchLabel).addComponent(searchTxt,32,32,32).addComponent(searchBtn,32,32,32).addComponent(backBtn,32,32,32)).addGap(10).addComponent(tableScrollPane,200,250,Short.MAX_VALUE).addGap(10));

        statusBar.setBackground(new java.awt.Color(10,25,60));
        statusLabel.setFont(new java.awt.Font("Segoe UI",0,11)); statusLabel.setForeground(new java.awt.Color(170,185,215)); statusLabel.setText("Ready");
        javax.swing.GroupLayout sbl = new javax.swing.GroupLayout(statusBar); statusBar.setLayout(sbl);
        sbl.setHorizontalGroup(sbl.createSequentialGroup().addGap(12).addComponent(statusLabel).addContainerGap(Short.MAX_VALUE,Short.MAX_VALUE));
        sbl.setVerticalGroup(sbl.createSequentialGroup().addGap(5).addComponent(statusLabel).addGap(5));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane()); getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup().addComponent(headerPanel,0,Short.MAX_VALUE,Short.MAX_VALUE).addGroup(layout.createSequentialGroup().addGap(15).addGroup(layout.createParallelGroup().addComponent(formCard,0,Short.MAX_VALUE,Short.MAX_VALUE).addComponent(btnPanel).addComponent(tableCard,0,Short.MAX_VALUE,Short.MAX_VALUE)).addGap(15)).addComponent(statusBar,0,Short.MAX_VALUE,Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createSequentialGroup().addComponent(headerPanel,-2,-2,-2).addGap(15).addComponent(formCard,-2,-2,-2).addGap(10).addComponent(btnPanel,-2,-2,-2).addGap(10).addComponent(tableCard,0,Short.MAX_VALUE,Short.MAX_VALUE).addGap(5).addComponent(statusBar,-2,-2,-2));
        pack(); setSize(800, 700);
    }// </editor-fold>//GEN-END:initComponents

    private void saveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveBtnActionPerformed
        if (!validateInputs()) return;
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            RouteService rs = (RouteService) r.lookup("route-service");
            Route saved = rs.saveRoute(buildRoute());
            if (Objects.nonNull(saved)) { JOptionPane.showMessageDialog(this,"Route saved successfully!","Success",JOptionPane.INFORMATION_MESSAGE); clearForm(); loadTable(); }
            else { JOptionPane.showMessageDialog(this,"Failed to save route.","Error",JOptionPane.ERROR_MESSAGE); }
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }//GEN-LAST:event_saveBtnActionPerformed

    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        int row = routeTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this,"Select a route to update.","Validation",JOptionPane.WARNING_MESSAGE); return; }
        if (!validateInputs()) return;
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            RouteService rs = (RouteService) r.lookup("route-service");
            int id = (int) tableModel.getValueAt(row, 0);
            Route route = buildRoute(); route.setId(id);
            Route updated = rs.updateRoute(route);
            if (Objects.nonNull(updated)) { JOptionPane.showMessageDialog(this,"Route updated successfully!","Success",JOptionPane.INFORMATION_MESSAGE); clearForm(); loadTable(); }
            else { JOptionPane.showMessageDialog(this,"Failed to update route.","Error",JOptionPane.ERROR_MESSAGE); }
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }//GEN-LAST:event_updateBtnActionPerformed

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        int row = routeTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this,"Select a route to delete.","Validation",JOptionPane.WARNING_MESSAGE); return; }
        int confirm = JOptionPane.showConfirmDialog(this,"Delete this route?","Confirm Delete",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) return;
        try {
            Registry r = LocateRegistry.getRegistry("127.0.0.1", 5050);
            RouteService rs = (RouteService) r.lookup("route-service");
            int id = (int) tableModel.getValueAt(row, 0);
            if (rs.hasActiveFlights(id)) { JOptionPane.showMessageDialog(this,"Cannot delete: route has active flights.","Business Rule",JOptionPane.ERROR_MESSAGE); return; }
            Route route = new Route(); route.setId(id);
            rs.deleteRoute(route);
            JOptionPane.showMessageDialog(this,"Route deleted successfully!","Success",JOptionPane.INFORMATION_MESSAGE);
            clearForm(); loadTable();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Error: "+ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }//GEN-LAST:event_deleteBtnActionPerformed

    private void searchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchBtnActionPerformed
        String kw = searchTxt.getText().trim().toLowerCase();
        tableModel.setRowCount(0);
        for (Route route : routeList) {
            if (route.getOriginCode().toLowerCase().contains(kw) || route.getDestinationCode().toLowerCase().contains(kw)) {
                tableModel.addRow(new Object[]{route.getId(),route.getOriginCode(),route.getDestinationCode(),route.getDistanceKm(),route.getDurationMinutes(),route.getFareMultiplier()});
            }
        }
        statusLabel.setText("Found "+tableModel.getRowCount()+" result(s).");
    }//GEN-LAST:event_searchBtnActionPerformed

    private void tableRowSelected() {
        int row = routeTable.getSelectedRow();
        if (row < 0) return;
        originTxt.setText(String.valueOf(tableModel.getValueAt(row,1)));
        destTxt.setText(String.valueOf(tableModel.getValueAt(row,2)));
        distTxt.setText(String.valueOf(tableModel.getValueAt(row,3)));
        durationTxt.setText(String.valueOf(tableModel.getValueAt(row,4)));
        multiplierTxt.setText(String.valueOf(tableModel.getValueAt(row,5)));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backBtn;
    private javax.swing.JPanel btnPanel;
    private javax.swing.JButton clearBtn;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JLabel destLabel;
    private javax.swing.JTextField destTxt;
    private javax.swing.JLabel distLabel;
    private javax.swing.JTextField distTxt;
    private javax.swing.JLabel durationLabel;
    private javax.swing.JTextField durationTxt;
    private javax.swing.JPanel formCard;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel iconLabel;
    private javax.swing.JLabel multiplierLabel;
    private javax.swing.JTextField multiplierTxt;
    private javax.swing.JLabel originLabel;
    private javax.swing.JTextField originTxt;
    private javax.swing.JTable routeTable;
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
    // End of variables declaration//GEN-END:variables
}
