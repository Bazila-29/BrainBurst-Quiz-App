package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import ui.custom.GradientPanel;
import ui.custom.GlassPanel;
import ui.custom.RoundedButton;
import assets.SoundManager;
import utils.Constants;

public class WelcomeScreen extends GradientPanel {
    private final Main coordinator;
    private JTextField nameField;
    private RoundedButton startBtn;
    private RoundedButton rulesBtn;
    private RoundedButton aboutBtn;
    private JLabel titleLabel;
    private JLabel subtitleLabel;
    private GlassPanel centralCard;

    public WelcomeScreen(Main coordinator) {
        this.coordinator = coordinator;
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

        // Center card with Login forms
        JPanel centerContainer = new JPanel(new GridBagLayout());
        centerContainer.setOpaque(false);

        centralCard = new GlassPanel(28);
        centralCard.setLayout(new BoxLayout(centralCard, BoxLayout.Y_AXIS));
        centralCard.setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));
        
        // Brand logo/Header in card
        titleLabel = new JLabel("BRAIN BURST");
        titleLabel.setFont(ThemeManager.getTitleFont(36));
        titleLabel.setForeground(ThemeManager.getTextPrimary());
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        subtitleLabel = new JLabel("CHALLENGE YOUR INTELLECT");
        subtitleLabel.setFont(ThemeManager.getBodyFont(11).deriveFont(Font.BOLD));
        subtitleLabel.setForeground(ThemeManager.getAccentColor());
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel enterNameLabel = new JLabel("Enter your name to begin:");
        enterNameLabel.setFont(ThemeManager.getBodyFont(13).deriveFont(Font.BOLD));
        enterNameLabel.setForeground(ThemeManager.getTextSecondary());
        enterNameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Custom styled Name input field
        nameField = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(255, 255, 255, 15));
                g2d.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                g2d.setColor(ThemeManager.getPanelBorder());
                g2d.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        nameField.setOpaque(false);
        nameField.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        nameField.setCaretColor(ThemeManager.getTextPrimary());
        nameField.setForeground(ThemeManager.getTextPrimary());
        nameField.setFont(ThemeManager.getBodyFont(14));
        nameField.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameField.setMaximumSize(new Dimension(280, 38));
        nameField.setPreferredSize(new Dimension(280, 38));

        // Start button
        startBtn = new RoundedButton("Start Quiz");
        startBtn.setMaximumSize(new Dimension(280, 42));
        startBtn.setPreferredSize(new Dimension(280, 42));
        startBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        startBtn.addActionListener(e -> handleStart());

        // Secondary rules/about buttons
        JPanel secondaryBtns = new JPanel(new GridLayout(1, 2, 10, 0));
        secondaryBtns.setOpaque(false);
        secondaryBtns.setMaximumSize(new Dimension(280, 36));

        rulesBtn = new RoundedButton("Rules");
        rulesBtn.setCornerRadius(12);
        rulesBtn.setCustomColors(new Color(255, 255, 255, 12), new Color(255, 255, 255, 30));
        rulesBtn.addActionListener(e -> {
            SoundManager.playClick();
            coordinator.showRules();
        });

        aboutBtn = new RoundedButton("About");
        aboutBtn.setCornerRadius(12);
        aboutBtn.setCustomColors(new Color(255, 255, 255, 12), new Color(255, 255, 255, 30));
        aboutBtn.addActionListener(e -> {
            SoundManager.playClick();
            coordinator.showAbout();
        });

        secondaryBtns.add(rulesBtn);
        secondaryBtns.add(aboutBtn);

        // Add to glass card
        centralCard.add(titleLabel);
        centralCard.add(Box.createVerticalStrut(4));
        centralCard.add(subtitleLabel);
        centralCard.add(Box.createVerticalStrut(30));
        centralCard.add(enterNameLabel);
        centralCard.add(Box.createVerticalStrut(10));
        centralCard.add(nameField);
        centralCard.add(Box.createVerticalStrut(18));
        centralCard.add(startBtn);
        centralCard.add(Box.createVerticalStrut(10));
        centralCard.add(secondaryBtns);

        // Responsive box layout constraints
        centralCard.setMaximumSize(new Dimension(340, 320));
        centralCard.setPreferredSize(new Dimension(340, 320));

        centerContainer.add(centralCard);
        add(centerContainer, BorderLayout.CENTER);

        // Refresh styles on theme swap
        ThemeManager.registerListener(newTheme -> updateThemeColors());
        updateThemeColors();
    }

    private void handleStart() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            SoundManager.playWrong();
            showCustomAlert("Authentication Failure", "Please enter your name to proceed.");
        } else {
            SoundManager.playClick();
            coordinator.showTopicSelection(name);
        }
    }

    private void showCustomAlert(String title, String message) {
        // Beautiful, custom glass-styled modal popup instead of dull gray JOptionPane
        JDialog alert = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), title, true);
        alert.setUndecorated(true);
        alert.setSize(300, 150);
        alert.setLocationRelativeTo(this);
        
        GlassPanel glass = new GlassPanel(20);
        glass.setLayout(new BoxLayout(glass, BoxLayout.Y_AXIS));
        glass.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel header = new JLabel(title);
        header.setFont(ThemeManager.getTitleFont(16));
        header.setForeground(ThemeManager.getErrorColor());
        header.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel msg = new JLabel("<html><center>" + message + "</center></html>");
        msg.setFont(ThemeManager.getBodyFont(12));
        msg.setForeground(ThemeManager.getTextPrimary());
        msg.setAlignmentX(Component.CENTER_ALIGNMENT);

        RoundedButton close = new RoundedButton("OK");
        close.setMaximumSize(new Dimension(100, 32));
        close.setAlignmentX(Component.CENTER_ALIGNMENT);
        close.addActionListener(e -> {
            SoundManager.playClick();
            alert.dispose();
        });

        glass.add(header);
        glass.add(Box.createVerticalStrut(10));
        glass.add(msg);
        glass.add(Box.createVerticalStrut(15));
        glass.add(close);

        // Fill background behind glass with gradient matching theme
        GradientPanel backgroundPanel = new GradientPanel();
        backgroundPanel.setLayout(new BorderLayout());
        backgroundPanel.add(glass, BorderLayout.CENTER);

        alert.setContentPane(backgroundPanel);
        alert.setVisible(true);
    }

    private void updateThemeColors() {
        titleLabel.setForeground(ThemeManager.getTextPrimary());
        subtitleLabel.setForeground(ThemeManager.getAccentColor());
        nameField.setCaretColor(ThemeManager.getTextPrimary());
        nameField.setForeground(ThemeManager.getTextPrimary());
        
        // Trigger complete repaint
        revalidate();
        repaint();
    }
}
