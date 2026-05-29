package ui.custom;

import javax.swing.JButton;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import ui.ThemeManager;

public class RoundedButton extends JButton {
    private float hoverProgress = 0f;
    private final Timer fadeTimer;
    private int cornerRadius = 16;
    private Color customBg = null;
    private Color customHoverBg = null;

    public RoundedButton(String text) {
        super(text);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setOpaque(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setFont(ThemeManager.getBodyFont(14).deriveFont(Font.BOLD));

        fadeTimer = new Timer(15, e -> {
            boolean mouseOver = getModel().isRollover();
            if (mouseOver && hoverProgress < 1.0f) {
                hoverProgress = Math.min(1.0f, hoverProgress + 0.12f);
                repaint();
            } else if (!mouseOver && hoverProgress > 0.0f) {
                hoverProgress = Math.max(0.0f, hoverProgress - 0.12f);
                repaint();
            } else {
                ((Timer) e.getSource()).stop();
            }
        });

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (!fadeTimer.isRunning()) {
                    fadeTimer.start();
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!fadeTimer.isRunning()) {
                    fadeTimer.start();
                }
            }
        });
    }

    public void setCornerRadius(int radius) {
        this.cornerRadius = radius;
        repaint();
    }

    public void setCustomColors(Color bg, Color hoverBg) {
        this.customBg = bg;
        this.customHoverBg = hoverBg;
        repaint();
    }

    private Color getInterpolatedColor(Color c1, Color c2, float ratio) {
        int r = (int) (c1.getRed() + ratio * (c2.getRed() - c1.getRed()));
        int g = (int) (c1.getGreen() + ratio * (c2.getGreen() - c1.getGreen()));
        int b = (int) (c1.getBlue() + ratio * (c2.getBlue() - c1.getBlue()));
        int a = (int) (c1.getAlpha() + ratio * (c2.getAlpha() - c1.getAlpha()));
        return new Color(r, g, b, a);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        Color baseColor = (customBg != null) ? customBg : ThemeManager.getButtonBg();
        Color hoverColor = (customHoverBg != null) ? customHoverBg : ThemeManager.getButtonHoverBg();

        if (!isEnabled()) {
            baseColor = new Color(120, 120, 120, 80);
            hoverColor = baseColor;
        }

        Color drawColor = getInterpolatedColor(baseColor, hoverColor, hoverProgress);

        // Draw shadow under button
        g2d.setColor(new Color(0, 0, 0, (int) (40 + 20 * hoverProgress)));
        g2d.fillRoundRect(0, 2, w - 1, h - 2, cornerRadius, cornerRadius);

        // Draw main button surface
        g2d.setColor(drawColor);
        g2d.fillRoundRect(0, 0, w - 1, h - 2, cornerRadius, cornerRadius);

        // Draw subtle accent border on hover
        if (hoverProgress > 0.01f && isEnabled()) {
            g2d.setColor(new Color(255, 255, 255, (int) (50 * hoverProgress)));
            g2d.drawRoundRect(0, 0, w - 1, h - 2, cornerRadius, cornerRadius);
        }

        // Draw text
        g2d.setColor(ThemeManager.getButtonText());
        g2d.setFont(getFont());
        
        java.awt.FontMetrics fm = g2d.getFontMetrics();
        java.awt.geom.Rectangle2D r = fm.getStringBounds(getText(), g2d);
        int x = (w - (int) r.getWidth()) / 2;
        int y = (h - (int) r.getHeight()) / 2 + fm.getAscent() - 1;

        g2d.drawString(getText(), x, y);
        g2d.dispose();
    }
}
