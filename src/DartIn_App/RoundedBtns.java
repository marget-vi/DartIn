package DartIn_App;

import javax.swing.*;
import java.awt.*;

public class RoundedBtns extends JButton {
    private final int radius;
    private Color borderColor = null;
    private int borderWidth = 5;

    public RoundedBtns(String text, int radius) {
        super(text);
        this.radius = radius;
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
    }

    public void setBorderColor(Color color) {
        this.borderColor = color;
        repaint();
    }

    public void setBorderWidth(int width) {
        this.borderWidth = width;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // background
        if (getModel().isPressed()) g2.setColor(getBackground().darker());
        else if (getModel().isRollover()) g2.setColor(getBackground().brighter());
        else g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);

        // border
        if (borderColor != null) {
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(borderWidth));
            int off = borderWidth / 2;
            g2.drawRoundRect(off, off, getWidth() - borderWidth - 1, getHeight() - borderWidth - 1, radius, radius);
        }

        g2.dispose();
        super.paintComponent(g); // text/icon on top
    }
}