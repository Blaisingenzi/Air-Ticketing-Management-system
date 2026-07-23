package view;

import java.awt.*;
import java.time.LocalDate;
import java.time.YearMonth;
import javax.swing.*;

public class DatePicker extends JDialog {

    private LocalDate selected;
    private int year, month, day;
    private JLabel monthYearLabel;
    private JPanel calendarGrid;

    public DatePicker(Frame owner, LocalDate initial) {
        super(owner, "Select Date", true);
        LocalDate base = initial != null ? initial : LocalDate.now();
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
        calWrap.setBorder(BorderFactory.createEmptyBorder(0, 8, 8, 8));
        calWrap.add(calendarGrid, BorderLayout.CENTER);

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 6));
        btnPanel.setBackground(Color.WHITE);
        JButton ok = new JButton("OK"); JButton cancel = new JButton("Cancel");
        UITheme.stylePrimary(ok); UITheme.styleDanger(cancel);
        ok.addActionListener(e -> { selected = LocalDate.of(year, month, day); dispose(); });
        cancel.addActionListener(e -> dispose());
        btnPanel.add(cancel); btnPanel.add(ok);

        add(top, BorderLayout.NORTH);
        add(calWrap, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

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
        int firstDow = ym.atDay(1).getDayOfWeek().getValue() % 7;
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

    /** Show the picker and return the chosen LocalDate, or null if cancelled. */
    public static LocalDate show(Component parent, LocalDate current) {
        Frame owner = parent instanceof Frame ? (Frame) parent : (Frame) SwingUtilities.getWindowAncestor(parent);
        DatePicker p = new DatePicker(owner, current);
        p.setVisible(true);
        return p.selected;
    }
}
