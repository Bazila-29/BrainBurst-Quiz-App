package ui.custom;

import javax.swing.JComponent;
import javax.swing.Timer;
import java.awt.BasicStroke;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import ui.ThemeManager;

public class CircularProgressBar extends JComponent {
    private float targetProgress = 0f; // 0.0 to 1.0
    private float currentProgress = 0f;
    private final Timer animationTimer;
    private int strokeWidth = 14;

    public CircularProgressBar() {
        animationTimer = new Timer(15, e -> {
            if (currentProgress < targetProgress) {
                currentProgress = Math.min(targetProgress, currentProgress + 0.02f);
                repaint();
            } else {
                ((Timer) e.getSource()).stop();
            }
        });
    }

    public void setProgress(float progress) {
        this.targetProgress = Math.max(0f, Math.min(1f, progress));
        this.currentProgress = 0f;
        repaint();
        if (animationTimer.isRunning()) {
            animationTimer.stop();
        }
        animationTimer.start();
    }

    public void setStrokeWidth(int width) {
        this.strokeWidth = width;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int size = Math.min(getWidth(), getHeight()) - strokeWidth * 2;
        int x = (getWidth() - size) / 2;
        int y = (getHeight() - size) / 2;

        // Draw background tracks
        g2d.setColor(new Color(255, 255, 255, 20));
        g2d.setStroke(new BasicStroke(strokeWidth, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2d.drawOval(x, y, size, size);

        // Draw glowing active progress arc
        g2d.setColor(ThemeManager.getAccentColor());
        g2d.drawArc(x, y, size, size, 90, (int) (-360 * currentProgress));

        // Draw central percentage text
        g2d.setColor(ThemeManager.getTextPrimary());
        g2d.setFont(ThemeManager.getTitleFont(28));
        
        String percentStr = String.format("%d%%", (int) (currentProgress * 100));
        java.awt.FontMetrics fm = g2d.getFontMetrics();
        java.awt.geom.Rectangle2D r = fm.getStringBounds(percentStr, g2d);
        int tx = (getWidth() - (int) r.getWidth()) / 2;
        int ty = (getHeight() - (int) r.getHeight()) / 2 + fm.getAscent();
        g2d.drawString(percentStr, tx, ty);

        // Draw subtext
        g2d.setFont(ThemeManager.getBodyFont(11).deriveFont(Font.BOLD));
        g2d.setColor(ThemeManager.getTextSecondary());
        String subtext = "ACCURACY";
        java.awt.FontMetrics fmSub = g2d.getFontMetrics();
        java.awt.geom.Rectangle2D rSub = fmSub.getStringBounds(subtext, g2d);
        int tsx = (getWidth() - (int) rSub.getWidth()) / 2;
        int tsy = ty + 16;
        g2d.drawString(subtext, tsx, tsy);

        g2d.dispose();
    }
}
// Small helper because java.awt.Color is imported implicitly in ThemeManager
class Color extends java.awt.Color {
    public Color(int r, int g, int b, int a) {
        super(r, g, b, a);
    }
}
