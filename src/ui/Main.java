package ui;

import javax.swing.*;
import java.awt.*;
import logic.QuizController;
import ui.custom.GradientPanel;
import ui.custom.GlassPanel;
import ui.custom.RoundedButton;
import assets.SoundManager;
import utils.Constants;

public class Main extends JFrame {
    private JPanel mainContentHolder;
    private JComponent activeScreen;
    
    // Device View Simulation State
    private boolean simulatedMobileMode = false;
    private JPanel simulatorBackdrop;
    private GlassPanel phoneBezel;
    private JPanel phoneScreenContainer;

    public Main() {
        super(Constants.APP_NAME);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        initComponents();
        showWelcome();
    }

    private void initComponents() {
        // Create full frame gradient backdrop
        simulatorBackdrop = new GradientPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (simulatedMobileMode) {
                    // Paint smooth translucent shadow overlay outside the phone bezel
                    Graphics2D g2d = (Graphics2D) g.create();
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2d.setColor(new Color(0, 0, 0, 110));
                    g2d.fillRect(0, 0, getWidth(), getHeight());
                    g2d.dispose();
                }
            }
        };
        simulatorBackdrop.setLayout(new BorderLayout());
        setContentPane(simulatorBackdrop);

        // Core central panel holder
        mainContentHolder = new JPanel(new CardLayout());
        mainContentHolder.setOpaque(false);

        // Setup Simulated Phone Bezel UI container
        phoneBezel = new GlassPanel(38) {
            @Override
            protected void paintComponent(Graphics g) {
                // Paint beautiful standard frosted glass phone casing
                super.paintComponent(g);
                
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int w = getWidth();
                int h = getHeight();

                // Draw Top Camera Sensor Notch
                g2d.setColor(new Color(15, 12, 28));
                g2d.fillRoundRect(w / 2 - 50, 0, 100, 20, 14, 14);

                // Draw Bottom Swipe Home Indicator line
                g2d.setColor(new Color(255, 255, 255, 90));
                g2d.fillRoundRect(w / 2 - 40, h - 8, 80, 4, 2, 2);

                // Draw Top Mock status bar text
                g2d.setColor(ThemeManager.getTextSecondary());
                g2d.setFont(ThemeManager.getBodyFont(10).deriveFont(Font.BOLD));
                g2d.drawString("5G 📶", 24, 25);
                g2d.drawString("100% 🔋", w - 66, 25);
                
                // Draw centered simulated time clock
                g2d.drawString("17:14 PM", w / 2 - 20, 25);

                g2d.dispose();
            }
        };
        phoneBezel.setLayout(new BorderLayout());
        // Enforce phone aspect padding inside casing
        phoneBezel.setBorder(BorderFactory.createEmptyBorder(35, 12, 18, 12));
        phoneBezel.setPreferredSize(new Dimension(Constants.MOBILE_WIDTH, Constants.MOBILE_HEIGHT));
        phoneBezel.setMaximumSize(new Dimension(Constants.MOBILE_WIDTH, Constants.MOBILE_HEIGHT));

        phoneScreenContainer = new JPanel(new BorderLayout());
        phoneScreenContainer.setOpaque(false);
        phoneBezel.add(phoneScreenContainer, BorderLayout.CENTER);

        // Display full screen by default
        simulatorBackdrop.add(mainContentHolder, BorderLayout.CENTER);

        // Frame properties
        setSize(Constants.DESKTOP_WIDTH, Constants.DESKTOP_HEIGHT);
        setLocationRelativeTo(null);

        // Refresh dynamic UI components on theme toggle
        ThemeManager.registerListener(newTheme -> {
            repaint();
        });
    }

    public void toggleDeviceView() {
        simulatedMobileMode = !simulatedMobileMode;
        
        // Cleanup active timers to avoid leaks before swap
        if (activeScreen instanceof QuizScreen) {
            ((QuizScreen) activeScreen).cleanup();
        }

        simulatorBackdrop.removeAll();

        if (simulatedMobileMode) {
            // Morph into Centered Mobile frame emulator
            JPanel centerFlex = new JPanel(new GridBagLayout());
            centerFlex.setOpaque(false);
            
            // Clean active screen from desktop holder and inject into phone wrapper
            mainContentHolder.removeAll();
            phoneScreenContainer.removeAll();
            phoneScreenContainer.add(activeScreen, BorderLayout.CENTER);
            
            centerFlex.add(phoneBezel);
            simulatorBackdrop.add(centerFlex, BorderLayout.CENTER);
            
            // Highlight Mobile simulation banner at the top
            JLabel infoBanner = new JLabel("📱 MOBILE DEVICE EMULATOR ACTIVE", SwingConstants.CENTER);
            infoBanner.setFont(ThemeManager.getBodyFont(10).deriveFont(Font.BOLD));
            infoBanner.setForeground(ThemeManager.getAccentColor());
            infoBanner.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
            simulatorBackdrop.add(infoBanner, BorderLayout.NORTH);
        } else {
            // Restore back to full Desktop client view
            phoneScreenContainer.removeAll();
            mainContentHolder.removeAll();
            mainContentHolder.add(activeScreen);
            
            simulatorBackdrop.add(mainContentHolder, BorderLayout.CENTER);
        }

        revalidate();
        repaint();
    }

    public void swapScreen(JComponent newScreen) {
        // Safely dispose active timers
        if (activeScreen instanceof QuizScreen) {
            ((QuizScreen) activeScreen).cleanup();
        }

        activeScreen = newScreen;

        if (simulatedMobileMode) {
            phoneScreenContainer.removeAll();
            phoneScreenContainer.add(activeScreen, BorderLayout.CENTER);
        } else {
            mainContentHolder.removeAll();
            mainContentHolder.add(activeScreen);
        }

        revalidate();
        repaint();
    }

    // --- Screen Navigation Methods ---

    public void showWelcome() {
        swapScreen(new WelcomeScreen(this));
    }

    public void showRules() {
        swapScreen(new RulesScreen(this));
    }

    public void showTopicSelection(String username) {
        swapScreen(new TopicSelectionScreen(this, username));
    }

    public void showDifficultySelection(String username, String topic) {
        swapScreen(new DifficultySelectionScreen(this, username, topic));
    }

    public void startQuiz(String username, String topic, String difficulty) {
        swapScreen(new QuizScreen(this, username, topic, difficulty));
    }

    public void showResult(QuizController controller) {
        swapScreen(new ResultScreen(this, controller));
    }

    public void showAbout() {
        swapScreen(new AboutScreen(this));
    }

    // --- Entry Main method ---
    public static void main(String[] args) {
        // Enforce anti-aliasing text properties across JVM before launch
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");

        SwingUtilities.invokeLater(() -> {
            try {
                // Setup sleek cross-platform Java Look and Feel
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception e) {
                // Fallback to default safely
            }
            Main app = new Main();
            app.setVisible(true);
        });
    }
}
