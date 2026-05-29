package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import ui.custom.GradientPanel;
import ui.custom.GlassPanel;
import ui.custom.RoundedButton;
import assets.SoundManager;

public class DifficultySelectionScreen extends GradientPanel {
    private final Main coordinator;
    private final String username;
    private final String topic;
    private JLabel headerLabel;
    private JLabel subtitleLabel;

    public DifficultySelectionScreen(Main coordinator, String username, String topic) {
        this.coordinator = coordinator;
        this.username = username;
        this.topic = topic;
        setLayout(new BorderLayout());
        initComponents();
    }

    private void initComponents() {
        // Upper utility panel containing Theme and Device layout switchers
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        topBar.setOpaque(false);

        RoundedButton themeToggle = new RoundedButton("🎨 Theme");
        themeToggle.setPreferredSize(new Dimension(100, 32));
        themeToggle.setCornerRadius(10);
        themeToggle.setCustomColors(new Color(255, 255, 255, 20), new Color(255, 255, 255, 45));
        themeToggle.addActionListener(e -> {
            SoundManager.playClick();
            ThemeManager.cycleTheme();
        });

        RoundedButton deviceToggle = new RoundedButton("📱 Mobile");
        deviceToggle.setPreferredSize(new Dimension(100, 32));
        deviceToggle.setCornerRadius(10);
        deviceToggle.setCustomColors(new Color(255, 255, 255, 20), new Color(255, 255, 255, 45));
        deviceToggle.addActionListener(e -> {
            SoundManager.playClick();
            coordinator.toggleDeviceView();
        });

        topBar.add(themeToggle);
        topBar.add(deviceToggle);
        add(topBar, BorderLayout.NORTH);

        // Center card container
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);

        GlassPanel centralCard = new GlassPanel(28);
        centralCard.setLayout(new BoxLayout(centralCard, BoxLayout.Y_AXIS));
        centralCard.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // Header Section
        headerLabel = new JLabel(topic.toUpperCase());
        headerLabel.setFont(ThemeManager.getTitleFont(28));
        headerLabel.setForeground(ThemeManager.getTextPrimary());
        headerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        subtitleLabel = new JLabel("SELECT DIFFICULTY LEVEL");
        subtitleLabel.setFont(ThemeManager.getBodyFont(11).deriveFont(Font.BOLD));
        subtitleLabel.setForeground(ThemeManager.getAccentColor());
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        centralCard.add(headerLabel);
        centralCard.add(Box.createVerticalStrut(2));
        centralCard.add(subtitleLabel);
        centralCard.add(Box.createVerticalStrut(25));

        // Difficulty Cards Container
        JPanel diffContainer = new JPanel();
        diffContainer.setLayout(new BoxLayout(diffContainer, BoxLayout.Y_AXIS));
        diffContainer.setOpaque(false);

        diffContainer.add(createDifficultyCard("Easy", "🟢 Relaxed Pace • 10 Basic Scenarios", new Color(16, 185, 129)));
        diffContainer.add(Box.createVerticalStrut(12));
        diffContainer.add(createDifficultyCard("Medium", "🟡 Balanced Timer • Intermediate Concepts", new Color(245, 158, 11)));
        diffContainer.add(Box.createVerticalStrut(12));
        diffContainer.add(createDifficultyCard("Hard", "🔴 Demanding • Complex Core Paradigms", new Color(239, 68, 68)));

        JScrollPane scrollPane = new JScrollPane(diffContainer);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setPreferredSize(new Dimension(6, 0));
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);

        centralCard.add(scrollPane);
        centralCard.add(Box.createVerticalStrut(20));

        // Footer Actions
        RoundedButton backBtn = new RoundedButton("Back to Topics");
        backBtn.setCornerRadius(12);
        backBtn.setMaximumSize(new Dimension(240, 38));
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        backBtn.setCustomColors(new Color(255, 255, 255, 12), new Color(255, 255, 255, 25));
        backBtn.addActionListener(e -> {
            SoundManager.playClick();
            coordinator.showTopicSelection(username);
        });
        centralCard.add(backBtn);

        centralCard.setMaximumSize(new Dimension(420, 520));
        centralCard.setPreferredSize(new Dimension(420, 520));

        centerWrapper.add(centralCard);
        add(centerWrapper, BorderLayout.CENTER);

        ThemeManager.registerListener(newTheme -> {
            headerLabel.setForeground(ThemeManager.getTextPrimary());
            subtitleLabel.setForeground(ThemeManager.getAccentColor());
            revalidate();
            repaint();
        });
    }

    private JButton createDifficultyCard(String level, String desc, Color glowColor) {
        JButton card = new JButton() {
            private float hoverProgress = 0f;
            private final Timer timer = new Timer(15, e -> {
                boolean isOver = getModel().isRollover();
                if (isOver && hoverProgress < 1.0f) {
                    hoverProgress = Math.min(1.0f, hoverProgress + 0.15f);
                    repaint();
                } else if (!isOver && hoverProgress > 0.0f) {
                    hoverProgress = Math.max(0.0f, hoverProgress - 0.15f);
                    repaint();
                } else {
                    ((Timer) e.getSource()).stop();
                }
            });

            {
                setOpaque(false);
                setContentAreaFilled(false);
                setBorderPainted(false);
                setFocusPainted(false);
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        if (!timer.isRunning()) timer.start();
                    }
                    @Override
                    public void mouseExited(MouseEvent e) {
                        if (!timer.isRunning()) timer.start();
                    }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int w = getWidth();
                int h = getHeight();

                // Draw backing card
                g2d.setColor(ThemeManager.getCardBg());
                g2d.fillRoundRect(0, 0, w - 1, h - 1, 16, 16);

                // Glow border blending
                Color borderC = ThemeManager.getPanelBorder();
                if (hoverProgress > 0.01f) {
                    int r = (int) (borderC.getRed() + hoverProgress * (glowColor.getRed() - borderC.getRed()));
                    int gr = (int) (borderC.getGreen() + hoverProgress * (glowColor.getGreen() - borderC.getGreen()));
                    int b = (int) (borderC.getBlue() + hoverProgress * (glowColor.getBlue() - borderC.getBlue()));
                    int a = (int) (borderC.getAlpha() + hoverProgress * (180 - borderC.getAlpha()));
                    g2d.setColor(new Color(r, gr, b, a));
                    g2d.setStroke(new BasicStroke(1.5f + 1.0f * hoverProgress));
                } else {
                    g2d.setColor(borderC);
                    g2d.setStroke(new BasicStroke(1.2f));
                }
                g2d.drawRoundRect(0, 0, w - 1, h - 1, 16, 16);

                // Text labels
                g2d.setColor(glowColor);
                g2d.setFont(ThemeManager.getTitleFont(18));
                g2d.drawString(level, 20, 32);

                g2d.setColor(ThemeManager.getTextSecondary());
                g2d.setFont(ThemeManager.getBodyFont(11));
                g2d.drawString(desc, 20, 52);

                g2d.dispose();
            }
        };

        card.setPreferredSize(new Dimension(360, 72));
        card.setMaximumSize(new Dimension(360, 72));
        card.addActionListener(e -> {
            SoundManager.playClick();
            coordinator.startQuiz(username, topic, level);
        });

        return card;
    }
}
