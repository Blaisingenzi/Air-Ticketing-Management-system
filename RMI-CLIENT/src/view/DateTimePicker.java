package view;

import java.awt.*;
import java.time.LocalDateTime;
import java.time.YearMonth;
import javax.swing.*;

public class DateTimePicker extends JDialog {

    private LocalDateTime selected;
    private int year, month, day;
    private JLabel monthYearLabel;
    private JPanel calendarGrid;
    private JSpinner hourSpinner, minSpinner;

    public DateTimePicker(Frame owner, LocalDateTime initial) {
        super(owner, "Select Date & Time", true);
        LocalDateTime base = initial != null ? initial : LocalDateTime.now();
        year = base.getYear(); month = base.getMonthValue(); day = base.getDayOfMonth();

        setLayout(new BorderLayout(8, 8));
        getContentPane().setBackground(Color.WHITE);

        // Navigation
        JPanel nav = new JPanel(new BorderLayout());
        nav.setBackground(new Color(10, 25, 60));
        JButton prev = new JButton("<"); JButton next = new JButton(">");
        styleNavBtn(prev); styleNavBtn(next);
        monthYearLabel = new JLabel("", SwingConstants.CENTER);
        monthYearLabel.setForeground(Color.WHITE);
        monthYearLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        nav.add(prev, BorderLayout.WEST);
        nav.add(monthYearLabel, BorderLayout.CENTER);
        nav.add(next, BorderLayout.EAST);
        prev.addActionListener(e -> { month--; if (month < 1) { month = 12; year--; } rebuildCalendar(); });
        next.addActionListener(e -> { month++; if (month > 12) { month = 1; year++; } rebuildCalendar(); });

        // Day headers
        JPanel headers = new JPanel(new GridLayout(1, 7, 2, 2));
        headers.setBackground(Color.WHITE);
        for (String d : new String[]{"Su","Mo","Tu","We","Th","Fr","Sa"}) {
            JLabel l = new JLabel(d, SwingConstants.CENTER);
            l.setFont(new Font("Segoe UI", Font.BOLD, 11));
            l.setForeground(new Color(10, 25, 60));
            headers.add(l);
        }

        calendarGrid = new JPanel(new GridLayout(6, 7, 2, 2));
        calendarGrid.setBackground(Color.WHITE);

        JPanel top = new JPanel(new BorderLayout(4, 4));
        top.setBackground(Color.WHITE);
        top.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));
        top.add(nav, BorderLayout.NORTH);
        top.add(headers, BorderLayout.CENTER);

        JPanel calWrap = new JPanel(new BorderLayout());
        calWrap.setBackground(Color.WHITE);
        calWrap.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
        calWrap.add(calendarGrid, BorderLayout.CENTER);

        // Time panel
        JPanel timePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 4));
        timePanel.setBackground(Color.WHITE);
        timePanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(10, 25, 60)), " Time (HH:MM) ",
            javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 11), new Color(10, 25, 60)));
        hourSpinner = new JSpinner(new SpinnerNumberModel(base.getHour(), 0, 23, 1));
        minSpinner = new JSpinner(new SpinnerNumberModel(base.getMinute(), 0, 59, 1));
        ((JSpinner.DefaultEditor) hourSpinner.getEditor()).getTextField().setColumns(2);
        ((JSpinner.DefaultEditor) minSpinner.getEditor()).getTextField().setColumns(2);
        timePanel.add(new JLabel("Hour:")); timePanel.add(hourSpinner);
        timePanel.add(new JLabel("  Min:")); timePanel.add(minSpinner);

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 6));
        btnPanel.setBackground(Color.WHITE);
        JButton ok = new JButton("OK"); JButton cancel = new JButton("Cancel");
        UITheme.stylePrimary(ok); UITheme.styleDanger(cancel);
        ok.addActionListener(e -> {
            selected = LocalDateTime.of(year, month, day,
                (int) hourSpinner.getValue(), (int) minSpinner.getValue());
            dispose();
        });
        cancel.addActionListener(e -> dispose());
        btnPanel.add(cancel); btnPanel.add(ok);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(Color.WHITE);
        bottom.add(timePanel, BorderLayout.CENTER);
        bottom.add(btnPanel, BorderLayout.SOUTH);

        add(top, BorderLayout.NORTH);
        add(calWrap, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        rebuildCalendar();
        pack();
        setResizable(false);
        setLocationRelativeTo(owner);
    }

    private void styleNavBtn(JButton b) {
        b.setBackground(new Color(10, 25, 60));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setPreferredSize(new Dimension(36, 28));
    }

    private void rebuildCalendar() {
        YearMonth ym = YearMonth.of(year, month);
        monthYearLabel.setText(ym.getMonth().getDisplayName(java.time.format.TextStyle.FULL, java.util.Locale.ENGLISH) + " " + year);
        calendarGrid.removeAll();
        int firstDow = ym.atDay(1).getDayOfWeek().getValue() % 7; // Sun=0
        int daysInMonth = ym.lengthOfMonth();
        for (int i = 0; i < firstDow; i++) calendarGrid.add(new JLabel());
        for (int d = 1; d <= daysInMonth; d++) {
            final int fd = d;
            JButton btn = new JButton(String.valueOf(d));
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            btn.setFocusPainted(false);
            btn.setMargin(new Insets(2, 2, 2, 2));
            if (d == day) {
                btn.setBackground(new Color(10, 25, 60));
                btn.setForeground(Color.WHITE);
                btn.setOpaque(true);
            } else {
                btn.setBackground(Color.WHITE);
                btn.setForeground(Color.DARK_GRAY);
            }
            btn.addActionListener(e -> { day = fd; rebuildCalendar(); });
            calendarGrid.add(btn);
        }
        int remaining = 42 - firstDow - daysInMonth;
        for (int i = 0; i < remaining; i++) calendarGrid.add(new JLabel());
        calendarGrid.revalidate(); calendarGrid.repaint();
    }

    /** Show the picker and return the chosen LocalDateTime, or null if cancelled. */
    public static LocalDateTime show(Component parent, LocalDateTime current) {
        Frame owner = parent instanceof Frame ? (Frame) parent : (Frame) SwingUtilities.getWindowAncestor(parent);
        DateTimePicker p = new DateTimePicker(owner, current);
        p.setVisible(true);
        return p.selected;
    }
}
