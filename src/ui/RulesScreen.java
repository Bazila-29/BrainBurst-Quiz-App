package ui;

import javax.swing.*;
import java.awt.*;
import ui.custom.GradientPanel;
import ui.custom.GlassPanel;
import ui.custom.RoundedButton;
import assets.SoundManager;
import utils.Constants;

public class RulesScreen extends GradientPanel {
    private final Main coordinator;
    private JLabel headerLabel;
    private GlassPanel centralCard;

    public RulesScreen(Main coordinator) {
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

        // Center container
        JPanel centerContainer = new JPanel(new GridBagLayout());
        centerContainer.setOpaque(false);

        centralCard = new GlassPanel(28);
        centralCard.setLayout(new BoxLayout(centralCard, BoxLayout.Y_AXIS));
        centralCard.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        headerLabel = new JLabel("QUIZ RULES");
        headerLabel.setFont(ThemeManager.getTitleFont(26));
        headerLabel.setForeground(ThemeManager.getTextPrimary());
        headerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sub = new JLabel("PLEASE READ CAREFULLY");
        sub.setFont(ThemeManager.getBodyFont(11).deriveFont(Font.BOLD));
        sub.setForeground(ThemeManager.getAccentColor());
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        centralCard.add(headerLabel);
        centralCard.add(Box.createVerticalStrut(2));
        centralCard.add(sub);
        centralCard.add(Box.createVerticalStrut(20));

        // Create lists of rules
        JPanel rulesListPanel = new JPanel();
        rulesListPanel.setLayout(new BoxLayout(rulesListPanel, BoxLayout.Y_AXIS));
        rulesListPanel.setOpaque(false);

        for (String rule : Constants.RULES) {
            JLabel ruleLabel = new JLabel("<html><body style='width: 320px; padding: 4px;'>" + rule + "</body></html>");
            ruleLabel.setFont(ThemeManager.getBodyFont(13));
            ruleLabel.setForeground(ThemeManager.getTextSecondary());
            ruleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            
            rulesListPanel.add(ruleLabel);
            rulesListPanel.add(Box.createVerticalStrut(10));
        }

        // Add a scrollpane for mobile compatibility
        JScrollPane scrollPane = new JScrollPane(rulesListPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setPreferredSize(new Dimension(6, 0));
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);

        centralCard.add(scrollPane);
        centralCard.add(Box.createVerticalStrut(20));

        // Action Buttons
        JPanel actionPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        actionPanel.setOpaque(false);
        actionPanel.setMaximumSize(new Dimension(380, 40));

        RoundedButton backBtn = new RoundedButton("Back");
        backBtn.setCornerRadius(12);
        backBtn.setCustomColors(new Color(255, 255, 255, 15), new Color(255, 255, 255, 30));
        backBtn.addActionListener(e -> {
            SoundManager.playClick();
            coordinator.showWelcome();
        });

        RoundedButton startBtn = new RoundedButton("Start!");
        startBtn.setCornerRadius(12);
        startBtn.addActionListener(e -> {
            SoundManager.playClick();
            coordinator.showWelcome(); // Returns and focuses user
        });

        actionPanel.add(backBtn);
        actionPanel.add(startBtn);
        centralCard.add(actionPanel);

        centralCard.setMaximumSize(new Dimension(420, 520));
        centralCard.setPreferredSize(new Dimension(420, 520));

        centerContainer.add(centralCard);
        add(centerContainer, BorderLayout.CENTER);

        ThemeManager.registerListener(newTheme -> {
            headerLabel.setForeground(ThemeManager.getTextPrimary());
            sub.setForeground(ThemeManager.getAccentColor());
            // Force redraw of children labels
            for (Component c : rulesListPanel.getComponents()) {
                if (c instanceof JLabel) {
                    c.setForeground(ThemeManager.getTextSecondary());
                }
            }
            revalidate();
            repaint();
        });
    }
}
