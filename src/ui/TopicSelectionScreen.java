package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import ui.custom.GradientPanel;
import ui.custom.GlassPanel;
import ui.custom.RoundedButton;
import assets.SoundManager;

public class TopicSelectionScreen extends GradientPanel {
    private final Main coordinator;
    private final String username;
    private JLabel welcomeLabel;
    private JLabel promptLabel;

    public TopicSelectionScreen(Main coordinator, String username) {
        this.coordinator = coordinator;
        this.username = username;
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

        // Center Panel with scrollable card grid
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);

        GlassPanel gridPanel = new GlassPanel(28);
        gridPanel.setLayout(new BoxLayout(gridPanel, BoxLayout.Y_AXIS));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header
        welcomeLabel = new JLabel("Welcome, " + username + "!");
        welcomeLabel.setFont(ThemeManager.getTitleFont(24));
        welcomeLabel.setForeground(ThemeManager.getTextPrimary());
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        promptLabel = new JLabel("CHOOSE A SUBJECT TO START");
        promptLabel.setFont(ThemeManager.getBodyFont(11).deriveFont(Font.BOLD));
        promptLabel.setForeground(ThemeManager.getAccentColor());
        promptLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        gridPanel.add(welcomeLabel);
        gridPanel.add(Box.createVerticalStrut(2));
        gridPanel.add(promptLabel);
        gridPanel.add(Box.createVerticalStrut(20));

        // Topic grid cards
        JPanel cardsGrid = new JPanel(new GridLayout(3, 2, 12, 12));
        cardsGrid.setOpaque(false);

        cardsGrid.add(createTopicCard("Java", "☕", new Color(248, 150, 30)));
        cardsGrid.add(createTopicCard("Python", "🐍", new Color(67, 97, 238)));
        cardsGrid.add(createTopicCard("AI/ML", "🤖", new Color(114, 9, 183)));
        cardsGrid.add(createTopicCard("DBMS", "🗄️", new Color(76, 201, 240)));
        cardsGrid.add(createTopicCard("Operating Systems", "💻", new Color(247, 37, 133)));
        cardsGrid.add(createTopicCard("General Knowledge", "🌍", new Color(60, 9, 108)));

        // Adapt grid size based on mobile aspect ratio
        JScrollPane scrollPane = new JScrollPane(cardsGrid);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setPreferredSize(new Dimension(6, 0));
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        gridPanel.add(scrollPane);
        gridPanel.add(Box.createVerticalStrut(15));

        // Navigation Footer
        RoundedButton backBtn = new RoundedButton("Back to Welcome");
        backBtn.setCornerRadius(12);
        backBtn.setMaximumSize(new Dimension(220, 38));
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        backBtn.setCustomColors(new Color(255, 255, 255, 12), new Color(255, 255, 255, 25));
        backBtn.addActionListener(e -> {
            SoundManager.playClick();
            coordinator.showWelcome();
        });
        gridPanel.add(backBtn);

        gridPanel.setMaximumSize(new Dimension(450, 560));
        gridPanel.setPreferredSize(new Dimension(450, 560));

        centerWrapper.add(gridPanel);
        add(centerWrapper, BorderLayout.CENTER);

        ThemeManager.registerListener(newTheme -> {
            welcomeLabel.setForeground(ThemeManager.getTextPrimary());
            promptLabel.setForeground(ThemeManager.getAccentColor());
            revalidate();
            repaint();
        });
    }

    private JButton createTopicCard(String topic, String emoji, Color accentColor) {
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

                // Draw backing glass fill
                g2d.setColor(ThemeManager.getCardBg());
                g2d.fillRoundRect(0, 0, w - 1, h - 1, 16, 16);

                // Blend card highlights based on hover
                Color borderC = ThemeManager.getPanelBorder();
                if (hoverProgress > 0.01f) {
                    // Blend from glass border to strong glowing colorful accent
                    int r = (int) (borderC.getRed() + hoverProgress * (accentColor.getRed() - borderC.getRed()));
                    int gr = (int) (borderC.getGreen() + hoverProgress * (accentColor.getGreen() - borderC.getGreen()));
                    int b = (int) (borderC.getBlue() + hoverProgress * (accentColor.getBlue() - borderC.getBlue()));
                    int a = (int) (borderC.getAlpha() + hoverProgress * (180 - borderC.getAlpha()));
                    g2d.setColor(new Color(r, gr, b, a));
                    g2d.setStroke(new BasicStroke(1.5f + 1.0f * hoverProgress));
                } else {
                    g2d.setColor(borderC);
                    g2d.setStroke(new BasicStroke(1.2f));
                }
                g2d.drawRoundRect(0, 0, w - 1, h - 1, 16, 16);

                // Draw contents
                g2d.setFont(ThemeManager.getTitleFont(26));
                g2d.drawString(emoji, 20, h / 2 + 8);

                g2d.setColor(ThemeManager.getTextPrimary());
                g2d.setFont(ThemeManager.getBodyFont(14).deriveFont(Font.BOLD));
                
                // Truncate long names for mobile layouts
                String nameToDraw = topic;
                if (w < 160 && topic.length() > 12) {
                    nameToDraw = topic.substring(0, 10) + "..";
                }
                g2d.drawString(nameToDraw, 62, h / 2 + 5);

                g2d.dispose();
            }
        };

        card.setPreferredSize(new Dimension(180, 72));
        card.addActionListener(e -> {
            SoundManager.playClick();
            coordinator.showDifficultySelection(username, topic);
        });

        return card;
    }
}
