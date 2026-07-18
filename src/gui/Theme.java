package gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;

public class Theme {

    // Background Colors
    public static final Color BACKGROUND = new Color(245, 248, 252);
    public static final Color PRIMARY = new Color(52, 152, 219);
    public static final Color PRIMARY_DARK = new Color(33, 97, 140);
    public static final Color SUCCESS = new Color(46, 204, 113);
    public static final Color DANGER = new Color(231, 76, 60);

    // Fonts
    public static final Font TITLE_FONT =
            new Font("Segoe UI", Font.BOLD, 24);

    public static final Font SUBTITLE_FONT =
            new Font("Segoe UI", Font.PLAIN, 14);

    public static final Font BUTTON_FONT =
            new Font("Segoe UI", Font.BOLD, 16);

    public static final Font LABEL_FONT =
            new Font("Segoe UI", Font.BOLD, 15);

    public static final Font TEXT_FONT =
            new Font("Segoe UI", Font.PLAIN, 15);

    // Style Button
    public static void styleButton(JButton button) {

        button.setBackground(PRIMARY);
        button.setForeground(Color.WHITE);

        button.setFont(BUTTON_FONT);

        button.setFocusPainted(false);

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setBorder(BorderFactory.createEmptyBorder(8,15,8,15));
    }

    // Style Label
    public static void styleLabel(JLabel label) {

        label.setFont(LABEL_FONT);

        label.setForeground(PRIMARY_DARK);
    }

    // Style TextField
    public static void styleTextField(JTextField field) {

        field.setFont(TEXT_FONT);

        Border border = BorderFactory.createLineBorder(PRIMARY);

        field.setBorder(border);
    }

}