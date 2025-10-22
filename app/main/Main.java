package src.app.main;

import src.app.gui.window.MainWindow;

import javax.swing.*;
import java.awt.*;


public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainWindow("Accounting");
        });
    }
}




class RoundedPanel extends JPanel {
    private int borderRadius = 20;  // You can change this to adjust the corner radius
    private Color borderColor = Color.BLACK; // Border color
    private Color backgroundColor = Color.WHITE; // Panel background color
    private int shadowOffset = 5;  // Shadow offset
    private Color shadowColor = new Color(0, 0, 0, 50);  // Semi-transparent black shadow

    public RoundedPanel() {
        setOpaque(false);  // Make the panel transparent so we can draw custom borders and shadow
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Cast Graphics to Graphics2D for better control
        Graphics2D g2d = (Graphics2D) g;
        // Anti-aliasing for smoothness
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Shadow
        g2d.setColor(shadowColor);
        g2d.fillRoundRect(shadowOffset, shadowOffset, getWidth() - shadowOffset * 2, getHeight() - shadowOffset * 2, borderRadius, borderRadius);

        // Background
        g2d.setColor(backgroundColor);
        g2d.fillRoundRect(0, 0, getWidth(), getHeight(), borderRadius, borderRadius);

        // Border
        g2d.setColor(borderColor);
        g2d.setStroke(new BasicStroke(2));  // Border thickness
        g2d.drawRoundRect(0, 0, getWidth(), getHeight(), borderRadius, borderRadius);
    }

    // Getter and setter for borderRadius
    public void setBorderRadius(int borderRadius) {
        this.borderRadius = borderRadius;
        repaint();
    }

    // Getter and setter for border color
    public void setBorderColor(Color borderColor) {
        this.borderColor = borderColor;
        repaint();
    }

    // Getter and setter for background color
    public void setBackgroundColor(Color backgroundColor) {
        this.backgroundColor = backgroundColor;
        repaint();
    }

    // Getter and setter for shadow color
    public void setShadowColor(Color shadowColor) {
        this.shadowColor = shadowColor;
        repaint();
    }

    // Getter and setter for shadow offset
    public void setShadowOffset(int shadowOffset) {
        this.shadowOffset = shadowOffset;
        repaint();
    }
}
