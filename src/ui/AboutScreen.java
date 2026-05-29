package ui;

import javax.swing.*;
import java.awt.*;
import ui.custom.GradientPanel;
import ui.custom.GlassPanel;
import ui.custom.RoundedButton;
import assets.SoundManager;
import utils.Constants;

public class AboutScreen extends GradientPanel {
    private final Main coordinator;
    private JLabel titleLabel;
    private JLabel subTitle;
    private GlassPanel centralCard;

    public AboutScreen(Main coordinator) {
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

        // Center card container
        JPanel centerContainer = new JPanel(new GridBagLayout());
        centerContainer.setOpaque(false);

        centralCard = new GlassPanel(28);
        centralCard.setLayout(new BoxLayout(centralCard, BoxLayout.Y_AXIS));
        centralCard.setBorder(BorderFactory.createEmptyBorder(25, 30, 20, 30));

        // Header
        titleLabel = new JLabel("ABOUT");
        titleLabel.setFont(ThemeManager.getTitleFont(28));
        titleLabel.setForeground(ThemeManager.getTextPrimary());
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        subTitle = new JLabel("BRAINBURST SYSTEM ARCHITECTURE");
        subTitle.setFont(ThemeManager.getBodyFont(11).deriveFont(Font.BOLD));
        subTitle.setForeground(ThemeManager.getAccentColor());
        subTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        centralCard.add(titleLabel);
        centralCard.add(Box.createVerticalStrut(2));
        centralCard.add(subTitle);
        centralCard.add(Box.createVerticalStrut(20));

        // Details content
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);

        // Subsections
        addSectionHeader(contentPanel, "🚀 Application Description");
        addSectionText(contentPanel, "BrainBurst is a high-fidelity desktop Java Quiz Application built from scratch using pure Java Swing custom 2D vector graphics. It delivers an interactive gaming environment featuring adaptive mobile-desktop frame simulation, customizable UI themes, and rich algorithmic question shuffling.");
        
        addSectionHeader(contentPanel, "🛠️ Technologies & Features");
        addSectionText(contentPanel, "• 100% Native Java: Utilizes standard AWT/Swing drawing frameworks with no third-party library dependencies.\n• Dynamic Theme Engine: 4 distinct custom styles (Cyberpunk, Ocean Breeze, Forest Emerald, Sunset Crimson).\n• Custom Synthesizer: Playback tones synthesized programmatically using the core Java Sound API (avoiding resource path issues).\n• Particle Physics: Falling celebration confetti physics running on high-precision Swing timer threads.\n• 180 Questions: Full comprehensive question database across 6 primary academic disciplines and 3 difficulties.");

        addSectionHeader(contentPanel, "💻 Engineering & OOP");
        addSectionText(contentPanel, "Developed adhering strictly to Clean Architecture and SOLID object-oriented design principles. Employs clean state controllers, modular screen decoupling, unified dynamic themes listeners, and concurrent asynchronous event-handling models.");

        // Developer Section with "Made by Bazila Khan"
        addSectionHeader(contentPanel, "✨ Developer Credits");
        addSectionText(contentPanel, "Designed, engineered and polished with love.\nPrimary Lead: " + Constants.DEVELOPER);

        // Social / Contact Mockups
        JPanel socialPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        socialPanel.setOpaque(false);
        socialPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel gitHub = new JLabel("🐙 GitHub");
        gitHub.setFont(ThemeManager.getBodyFont(11).deriveFont(Font.BOLD));
        gitHub.setForeground(ThemeManager.getAccentColor());
        
        JLabel linkedin = new JLabel("💼 LinkedIn");
        linkedin.setFont(ThemeManager.getBodyFont(11).deriveFont(Font.BOLD));
        linkedin.setForeground(ThemeManager.getAccentColor());
        
        JLabel email = new JLabel("📧 Mail");
        email.setFont(ThemeManager.getBodyFont(11).deriveFont(Font.BOLD));
        email.setForeground(ThemeManager.getAccentColor());

        socialPanel.add(gitHub);
        socialPanel.add(linkedin);
        socialPanel.add(email);
        
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(socialPanel);

        // Scroll wrap for mobile bounds
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setPreferredSize(new Dimension(6, 0));
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);

        centralCard.add(scrollPane);
        centralCard.add(Box.createVerticalStrut(15));

        // Footer Section
        JPanel footerPanel = new JPanel();
        footerPanel.setLayout(new BoxLayout(footerPanel, BoxLayout.Y_AXIS));
        footerPanel.setOpaque(false);
        footerPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel madeBy = new JLabel("Made by " + Constants.DEVELOPER);
        madeBy.setFont(ThemeManager.getBodyFont(11).deriveFont(Font.BOLD));
        madeBy.setForeground(ThemeManager.getTextSecondary());
        madeBy.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel year = new JLabel("© 2026 • All Rights Reserved");
        year.setFont(ThemeManager.getBodyFont(9));
        year.setForeground(ThemeManager.getPanelBorder());
        year.setAlignmentX(Component.CENTER_ALIGNMENT);

        footerPanel.add(madeBy);
        footerPanel.add(year);

        centralCard.add(footerPanel);
        centralCard.add(Box.createVerticalStrut(15));

        // Back Action Button
        RoundedButton backBtn = new RoundedButton("Back to Home");
        backBtn.setCornerRadius(12);
        backBtn.setMaximumSize(new Dimension(220, 38));
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        backBtn.addActionListener(e -> {
            SoundManager.playClick();
            coordinator.showWelcome();
        });
        centralCard.add(backBtn);

        centralCard.setMaximumSize(new Dimension(440, 530));
        centralCard.setPreferredSize(new Dimension(440, 530));

        centerContainer.add(centralCard);
        add(centerContainer, BorderLayout.CENTER);

        ThemeManager.registerListener(newTheme -> {
            titleLabel.setForeground(ThemeManager.getTextPrimary());
            subTitle.setForeground(ThemeManager.getAccentColor());
            madeBy.setForeground(ThemeManager.getTextSecondary());
            gitHub.setForeground(ThemeManager.getAccentColor());
            linkedin.setForeground(ThemeManager.getAccentColor());
            email.setForeground(ThemeManager.getAccentColor());

            // Redraw children
            for (Component c : contentPanel.getComponents()) {
                if (c instanceof JLabel) {
                    if (c.getName() != null && c.getName().equals("header")) {
                        c.setForeground(ThemeManager.getTextPrimary());
                    } else {
                        c.setForeground(ThemeManager.getTextSecondary());
                    }
                }
            }
            revalidate();
            repaint();
        });
    }

    private void addSectionHeader(JPanel p, String title) {
        JLabel header = new JLabel(title);
        header.setName("header");
        header.setFont(ThemeManager.getBodyFont(13).deriveFont(Font.BOLD));
        header.setForeground(ThemeManager.getTextPrimary());
        header.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(Box.createVerticalStrut(12));
        p.add(header);
        p.add(Box.createVerticalStrut(4));
    }

    private void addSectionText(JPanel p, String text) {
        // Multi line support using HTML formatting
        String formatted = text.replace("\n", "<br>");
        JLabel desc = new JLabel("<html><body style='width: 320px; text-align: justify;'>" + formatted + "</body></html>");
        desc.setFont(ThemeManager.getBodyFont(12));
        desc.setForeground(ThemeManager.getTextSecondary());
        desc.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(desc);
    }
}
