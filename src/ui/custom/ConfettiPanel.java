package ui.custom;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ConfettiPanel extends JPanel {
    private final List<Particle> particles = new ArrayList<>();
    private final Timer animationTimer;
    private final Random random = new Random();
    private boolean active = false;

    private static final Color[] CONFETTI_COLORS = {
        new Color(255, 61, 0),    // Vibrant Red
        new Color(0, 229, 255),   // Neon Cyan
        new Color(255, 234, 0),   // Bright Yellow
        new Color(0, 230, 118),   // Emerald Green
        new Color(213, 0, 249),   // Electric Violet
        new Color(255, 145, 0)    // Tangerine Orange
    };

    public ConfettiPanel() {
        setOpaque(false);
        setDoubleBuffered(true);

        animationTimer = new Timer(20, e -> {
            if (active) {
                updateParticles();
                repaint();
            }
        });
    }

    public void startCelebration() {
        particles.clear();
        int width = getWidth() > 0 ? getWidth() : 800;
        int height = getHeight() > 0 ? getHeight() : 600;

        // Spawn 150 unique colorful particles
        for (int i = 0; i < 150; i++) {
            particles.add(new Particle(
                random.nextFloat() * width,
                -random.nextFloat() * 200 - 20, // Spawn just above screen
                (random.nextFloat() * 4 - 2),    // vx
                (random.nextFloat() * 3 + 2),    // vy
                CONFETTI_COLORS[random.nextInt(CONFETTI_COLORS.length)],
                random.nextInt(8) + 6,           // size
                random.nextInt(2)                // shape: 0=rect, 1=oval
            ));
        }

        active = true;
        animationTimer.start();
    }

    public void stopCelebration() {
        active = false;
        animationTimer.stop();
        particles.clear();
        repaint();
    }

    private void updateParticles() {
        int width = getWidth();
        int height = getHeight();

        for (Particle p : particles) {
            p.x += p.vx;
            p.y += p.vy;
            
            // Add subtle horizontal swaying using a sine wave
            p.x += Math.sin(p.y / 30.0) * 0.5;

            // Apply minor air resistance and gravity
            p.vy = Math.min(6f, p.vy + 0.05f); // Terminal velocity cap

            // Rotation
            p.angle += p.rotationSpeed;

            // Recyclability: if they hit bottom, respawn at top to keep celebration running!
            if (p.y > height + 20) {
                p.y = -20;
                p.x = random.nextFloat() * (width > 0 ? width : 800);
                p.vy = random.nextFloat() * 3 + 2;
                p.vx = random.nextFloat() * 4 - 2;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        if (!active || particles.isEmpty()) return;

        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (Particle p : particles) {
            g2d.setColor(p.color);
            Graphics2D gParticle = (Graphics2D) g2d.create();
            gParticle.translate(p.x, p.y);
            gParticle.rotate(p.angle);

            int size = p.size;
            if (p.shapeType == 0) {
                // Draw rotating paper ribbon
                gParticle.fillRect(-size / 2, -size / 4, size, size / 2);
            } else {
                // Draw circular/oval flake
                gParticle.fillOval(-size / 2, -size / 2, size, size);
            }
            gParticle.dispose();
        }

        g2d.dispose();
        super.paintComponent(g);
    }

    private static class Particle {
        float x, y;
        float vx, vy;
        Color color;
        int size;
        int shapeType;
        double angle;
        double rotationSpeed;

        Particle(float x, float y, float vx, float vy, Color color, int size, int shapeType) {
            this.x = x;
            this.y = y;
            this.vx = vx;
            this.vy = vy;
            this.color = color;
            this.size = size;
            this.shapeType = shapeType;
            this.angle = new Random().nextDouble() * Math.PI * 2;
            this.rotationSpeed = (new Random().nextDouble() * 0.15) - 0.075;
        }
    }
}
