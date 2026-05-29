package ui.custom;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.LinearGradientPaint;
import java.awt.RenderingHints;
import java.awt.geom.Point2D;
import ui.ThemeManager;

public class GradientPanel extends JPanel {
    
    public GradientPanel() {
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int w = getWidth();
        int h = getHeight();
        
        Point2D start = new Point2D.Float(0, 0);
        Point2D end = new Point2D.Float(w, h);
        float[] dist = {0.0f, 1.0f};
        java.awt.Color[] colors = {ThemeManager.getBackgroundStart(), ThemeManager.getBackgroundEnd()};
        
        if (w > 0 && h > 0) {
            LinearGradientPaint p = new LinearGradientPaint(start, end, dist, colors);
            g2d.setPaint(p);
            g2d.fillRect(0, 0, w, h);
        }
        
        g2d.dispose();
        super.paintComponent(g);
    }
}
