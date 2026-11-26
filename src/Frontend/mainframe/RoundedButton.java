package src.Frontend.mainframe;

import javax.swing.*;
import java.awt.*;

public class RoundedButton extends JButton {

    private Color buttonColor;

    public RoundedButton(
            String text,
            Color buttonColor,
            Color textColor) {

        super(text);

        this.buttonColor = buttonColor;

        setFont(new Font("SansSerif", Font.BOLD, 14));
        setForeground(textColor);

        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);

        setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        setPreferredSize(new Dimension(130, 42));
    }

    @Override
    protected void paintComponent(Graphics graphics) {

        Graphics2D g = (Graphics2D) graphics.create();

        g.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        Color fill = getModel().isRollover()
                ? Theme.PRIMARY_HOVER
                : buttonColor;

        g.setColor(fill);

        g.fillRoundRect(
                0, 0,
                getWidth(), getHeight(),
                12, 12
        );

        g.dispose();

        super.paintComponent(graphics);
    }
}