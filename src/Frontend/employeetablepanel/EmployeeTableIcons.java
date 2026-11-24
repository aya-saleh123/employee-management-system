package src.Frontend.employeetablepanel;

import javax.swing.Icon;
import javax.swing.JOptionPane;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/** Custom icons used by the employee table and its dialogs. */
public final class EmployeeTableIcons {
    private EmployeeTableIcons() { }

    public static class TrashIcon implements Icon {
        @Override public int getIconWidth() { return 17; }
        @Override public int getIconHeight() { return 18; }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(1.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.drawRoundRect(x + 3, y + 4, 11, 11, 2, 2);
            g2.drawLine(x + 2, y + 3, x + 15, y + 3);
            g2.drawLine(x + 6, y + 1, x + 11, y + 1);
            g2.drawLine(x + 7, y + 1, x + 7, y + 3);
            g2.drawLine(x + 10, y + 1, x + 10, y + 3);
            g2.drawLine(x + 7, y + 7, x + 7, y + 12);
            g2.drawLine(x + 10, y + 7, x + 10, y + 12);
            g2.dispose();
        }
    }

    public static class MessageIcon implements Icon {
        private final int type;
        public MessageIcon(int type) { this.type = type; }
        @Override public int getIconWidth() { return 40; }
        @Override public int getIconHeight() { return 40; }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Color color = Color.decode("#5B43D6");
            if (type == JOptionPane.ERROR_MESSAGE) {
                color = Color.decode("#EF4444");
            } else if (type == JOptionPane.INFORMATION_MESSAGE) {
                color = Color.decode("#7B61FF");
            }

            g2.setColor(color);
            g2.fillOval(x + 2, y + 2, 36, 36);
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Inter", Font.BOLD, 23));

            String symbol = type == JOptionPane.WARNING_MESSAGE ? "!"
                    : type == JOptionPane.ERROR_MESSAGE ? "×"
                    : type == JOptionPane.INFORMATION_MESSAGE ? "i" : "✓";

            FontMetrics fm = g2.getFontMetrics();
            int textX = x + (40 - fm.stringWidth(symbol)) / 2;
            int textY = y + ((40 - fm.getHeight()) / 2) + fm.getAscent();
            g2.drawString(symbol, textX, textY);
            g2.dispose();
        }
    }
}
