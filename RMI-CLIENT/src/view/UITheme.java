package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

public class UITheme {

    public static final Color NAVY       = new Color(10, 25, 60);
    public static final Color NAVY_LIGHT = new Color(20, 45, 100);
    public static final Color GOLD       = new Color(212, 175, 55);
    public static final Color WHITE      = Color.WHITE;
    public static final Color LIGHT_BG   = new Color(245, 247, 252);
    public static final Color BORDER_CLR = new Color(180, 190, 210);
    public static final Color SUCCESS    = new Color(34, 139, 34);
    public static final Color DANGER     = new Color(180, 30, 30);
    public static final Color ROW_ALT    = new Color(232, 238, 252);
    public static final Color TEXT_DARK  = new Color(20, 20, 40);

    public static final Font FONT_TITLE  = new Font("Segoe UI", Font.BOLD, 22);
    public static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_LABEL  = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_FIELD  = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_BTN    = new Font("Segoe UI", Font.BOLD, 12);
    public static final Font FONT_TABLE  = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_TH     = new Font("Segoe UI", Font.BOLD, 12);

    public static void styleButton(JButton btn, Color bg, Color fg, Color border) {
        btn.setFont(FONT_BTN);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorderPainted(true);
        btn.setBorder(new CompoundBorder(new LineBorder(border, 1, true), new EmptyBorder(7, 16, 7, 16)));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public static void stylePrimary(JButton btn) {
        styleButton(btn, NAVY, WHITE, GOLD);
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { btn.setBackground(NAVY_LIGHT); btn.setForeground(GOLD); }
            public void mouseExited(java.awt.event.MouseEvent e)  { btn.setBackground(NAVY); btn.setForeground(WHITE); }
        });
    }

    public static void styleDanger(JButton btn) {
        styleButton(btn, DANGER, WHITE, new Color(140, 20, 20));
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { btn.setBackground(new Color(200, 40, 40)); }
            public void mouseExited(java.awt.event.MouseEvent e)  { btn.setBackground(DANGER); }
        });
    }

    public static void styleSuccess(JButton btn) {
        styleButton(btn, SUCCESS, WHITE, new Color(20, 100, 20));
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { btn.setBackground(new Color(40, 160, 40)); }
            public void mouseExited(java.awt.event.MouseEvent e)  { btn.setBackground(SUCCESS); }
        });
    }

    public static void styleField(JTextField f) {
        f.setFont(FONT_FIELD);
        f.setBorder(new CompoundBorder(new LineBorder(BORDER_CLR, 1, true), new EmptyBorder(5, 8, 5, 8)));
        f.setBackground(WHITE);
    }

    public static void styleField(JPasswordField f) {
        f.setFont(FONT_FIELD);
        f.setBorder(new CompoundBorder(new LineBorder(BORDER_CLR, 1, true), new EmptyBorder(5, 8, 5, 8)));
    }

    public static void styleCombo(JComboBox f) {
        f.setFont(FONT_FIELD);
        f.setBackground(WHITE);
    }

    public static void styleLabel(JLabel lbl) {
        lbl.setFont(FONT_LABEL);
        lbl.setForeground(TEXT_DARK);
    }

    public static void styleTable(JTable table) {
        table.setFont(FONT_TABLE);
        table.setRowHeight(28);
        table.setGridColor(BORDER_CLR);
        table.setSelectionBackground(NAVY_LIGHT);
        table.setSelectionForeground(WHITE);
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setFillsViewportHeight(true);
        JTableHeader h = table.getTableHeader();
        h.setFont(FONT_TH);
        h.setBackground(NAVY);
        h.setForeground(GOLD);
        h.setBorder(new LineBorder(NAVY, 1));
        h.setReorderingAllowed(false);
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                setBorder(new EmptyBorder(0, 8, 0, 8));
                if (!sel) { setBackground(row % 2 == 0 ? WHITE : ROW_ALT); setForeground(TEXT_DARK); }
                return this;
            }
        });
    }

    public static JPanel makeHeaderPanel(String icon, String title, String sub) {
        JPanel p = new JPanel(new BorderLayout(12, 0));
        p.setBackground(NAVY);
        p.setBorder(new EmptyBorder(16, 20, 16, 20));
        JLabel ico = new JLabel(icon);
        ico.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        ico.setForeground(GOLD);
        JLabel t = new JLabel(title);
        t.setFont(FONT_TITLE);
        t.setForeground(GOLD);
        JLabel s = new JLabel(sub);
        s.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        s.setForeground(new Color(170, 185, 215));
        JPanel txt = new JPanel(new GridLayout(2, 1, 0, 2));
        txt.setOpaque(false);
        txt.add(t); txt.add(s);
        p.add(ico, BorderLayout.WEST);
        p.add(txt, BorderLayout.CENTER);
        return p;
    }

    public static JPanel makeStatusBar(String left) {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(NAVY);
        bar.setBorder(new EmptyBorder(4, 12, 4, 12));
        JLabel l = new JLabel(left);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        l.setForeground(new Color(170, 185, 215));
        JLabel r = new JLabel("Air Ticketing Management System  |  Student ID: 27488");
        r.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        r.setForeground(new Color(130, 145, 175));
        bar.add(l, BorderLayout.WEST);
        bar.add(r, BorderLayout.EAST);
        return bar;
    }
}
