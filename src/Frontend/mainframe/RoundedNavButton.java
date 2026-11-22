package src.Frontend.mainframe;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RoundedNavButton extends JButton {

    private final boolean selected;

    public RoundedNavButton(String text, boolean selected) {

        super(text);

        this.selected = selected;

        setHorizontalAlignment(SwingConstants.LEFT);

        setFont(new Font(
                "SansSerif",
                selected ? Font.BOLD : Font.PLAIN,
                13
        ));

        setForeground(
                selected ? Color.WHITE : Theme.text()
        );

        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);

        setBorder(new EmptyBorder(12, 13, 12, 10));

        setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 44)
        );

        setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
    }

    @Override
    protected void paintComponent(Graphics graphics) {

        Graphics2D g = (Graphics2D) graphics.create();

        g.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        if (selected) {

            g.setColor(Theme.PRIMARY);

            g.fillRoundRect(
                    0, 0,
                    getWidth(), getHeight(),
                    10, 10
            );

        } else if (getModel().isRollover()) {

            g.setColor(Theme.subtle());

            g.fillRoundRect(
                    0, 0,
                    getWidth(), getHeight(),
                    10, 10
            );
        }

        g.dispose();

        super.paintComponent(graphics);
    }
}