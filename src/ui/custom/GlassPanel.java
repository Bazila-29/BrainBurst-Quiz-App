package ui.custom;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import ui.ThemeManager;

public class GlassPanel extends JPanel {
    private int cornerRadius = 24;

    public GlassPanel() {
        setOpaque(false);
    }

    public GlassPanel(int radius) {
        this.cornerRadius = radius;
        setOpaque(false);
    }

    public void setCornerRadius(int radius) {
        this.cornerRadius = radius;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int w = getWidth();
        int h = getHeight();
        
        // Paint background glass
        g2d.setColor(ThemeManager.getPanelBg());
        g2d.fillRoundRect(0, 0, w - 1, h - 1, cornerRadius, cornerRadius);
        
        // Paint outer glow border
        g2d.setColor(ThemeManager.getPanelBorder());
        g2d.setStroke(new BasicStroke(1.5f));
        g2d.drawRoundRect(0, 0, w - 1, h - 1, cornerRadius, cornerRadius);
        
        g2d.dispose();
        super.paintComponent(g);
    }
}
