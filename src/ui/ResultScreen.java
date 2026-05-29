package ui;

import javax.swing.*;
import java.awt.*;
import ui.custom.GradientPanel;
import ui.custom.GlassPanel;
import ui.custom.RoundedButton;
import ui.custom.CircularProgressBar;
import ui.custom.ConfettiPanel;
import logic.QuizController;
import assets.SoundManager;

public class ResultScreen extends GradientPanel {
    private final Main coordinator;
    private final QuizController controller;
    
    private JLayeredPane layeredPane;
    private ConfettiPanel confetti;
    
    private JLabel scoreHeader;
    private JLabel resultTitle;
    private JLabel performanceMsg;
    private GlassPanel scorecardCard;

    public ResultScreen(Main coordinator, QuizController controller) {
        this.coordinator = coordinator;
        this.controller = controller;
        setLayout(new BorderLayout());
        initComponents();
        triggerCelebrationIfHigh();
    }

    private void initComponents() {
        // Create Layered Pane to hold background elements + floating confetti particles
        layeredPane = new JLayeredPane();
        layeredPane.setLayout(null);
        add(layeredPane, BorderLayout.CENTER);

        // Core GUI Panel containing scorecard
        JPanel scorecardPanel = new JPanel(new GridBagLayout());
        scorecardPanel.setOpaque(false);
        
        scorecardCard = new GlassPanel(28);
        scorecardCard.setLayout(new BoxLayout(scorecardCard, BoxLayout.Y_AXIS));
        scorecardCard.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // Result Title Header
        resultTitle = new JLabel("SCORECARD");
        resultTitle.setFont(ThemeManager.getTitleFont(28));
        resultTitle.setForeground(ThemeManager.getTextPrimary());
        resultTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sub = new JLabel("COMPLETED EXAM PROGRESSION");
        sub.setFont(ThemeManager.getBodyFont(11).deriveFont(Font.BOLD));
        sub.setForeground(ThemeManager.getAccentColor());
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        scorecardCard.add(resultTitle);
        scorecardCard.add(Box.createVerticalStrut(2));
        scorecardCard.add(sub);
        scorecardCard.add(Box.createVerticalStrut(15));

        // Embed Circular Progress Bar
        CircularProgressBar progressRing = new CircularProgressBar();
        progressRing.setPreferredSize(new Dimension(140, 140));
        progressRing.setMaximumSize(new Dimension(140, 140));
        progressRing.setAlignmentX(Component.CENTER_ALIGNMENT);
        scorecardCard.add(progressRing);
        scorecardCard.add(Box.createVerticalStrut(12));

        // Display Score & Performance Tier
        int totalCorrect = controller.getSession().getCorrectAnswersCount();
        int totalQuestions = controller.getQuestionsCount();
        float accuracyRatio = (float) totalCorrect / totalQuestions;

        // Custom performance feedback matching accuracy thresholds
        String performanceTier;
        Color feedbackColor;
        if (accuracyRatio >= 0.8f) {
            performanceTier = "Excellent! You are a master! 🏆";
            feedbackColor = ThemeManager.getSuccessColor();
        } else if (accuracyRatio >= 0.6f) {
            performanceTier = "Good Job! Great competence! 👍";
            feedbackColor = ThemeManager.getAccentColor();
        } else {
            performanceTier = "Needs Improvement. Keep studying! 📖";
            feedbackColor = ThemeManager.getErrorColor();
        }

        performanceMsg = new JLabel(performanceTier);
        performanceMsg.setFont(ThemeManager.getBodyFont(13).deriveFont(Font.BOLD));
        performanceMsg.setForeground(feedbackColor);
        performanceMsg.setAlignmentX(Component.CENTER_ALIGNMENT);
        scorecardCard.add(performanceMsg);
        scorecardCard.add(Box.createVerticalStrut(15));

        // Stats grid
        JPanel statsGrid = new JPanel(new GridLayout(2, 2, 10, 10));
        statsGrid.setOpaque(false);
        statsGrid.setMaximumSize(new Dimension(360, 90));

        statsGrid.add(createStatBubble("Final Score", String.valueOf(controller.getSession().getScore()), ThemeManager.getAccentColor()));
        statsGrid.add(createStatBubble("Correct", totalCorrect + " / " + totalQuestions, ThemeManager.getSuccessColor()));
        statsGrid.add(createStatBubble("Wrong", String.valueOf(controller.getSession().getWrongAnswersCount()), ThemeManager.getErrorColor()));
        statsGrid.add(createStatBubble("Max Streak", "🔥 " + controller.getSession().getMaxStreak(), new Color(255, 150, 0)));

        scorecardCard.add(statsGrid);
        scorecardCard.add(Box.createVerticalStrut(20));

        // Navigation Actions
        JPanel actionPanel = new JPanel(new GridLayout(1, 3, 10, 0));
        actionPanel.setOpaque(false);
        actionPanel.setMaximumSize(new Dimension(360, 38));

        RoundedButton playAgainBtn = new RoundedButton("Play Again");
        playAgainBtn.setCornerRadius(12);
        playAgainBtn.addActionListener(e -> {
            stopCelebration();
            SoundManager.playClick();
            coordinator.startQuiz(
                controller.getSession().getUsername(),
                controller.getSession().getTopic(),
                controller.getSession().getDifficulty()
            );
        });

        RoundedButton homeBtn = new RoundedButton("Home");
        homeBtn.setCornerRadius(12);
        homeBtn.setCustomColors(new Color(255, 255, 255, 12), new Color(255, 255, 255, 25));
        homeBtn.addActionListener(e -> {
            stopCelebration();
            SoundManager.playClick();
            coordinator.showWelcome();
        });

        RoundedButton exitBtn = new RoundedButton("Exit");
        exitBtn.setCornerRadius(12);
        exitBtn.setCustomColors(new Color(255, 68, 68, 40), new Color(255, 68, 68, 70));
        exitBtn.addActionListener(e -> {
            stopCelebration();
            SoundManager.playClick();
            System.exit(0);
        });

        actionPanel.add(playAgainBtn);
        actionPanel.add(homeBtn);
        actionPanel.add(exitBtn);

        scorecardCard.add(actionPanel);

        scorecardCard.setMaximumSize(new Dimension(420, 550));
        scorecardCard.setPreferredSize(new Dimension(420, 550));

        scorecardPanel.add(scorecardCard);
        
        // Add content panel to layered pane
        layeredPane.add(scorecardPanel, JLayeredPane.DEFAULT_LAYER);

        // Add confetti particle system to floating layer
        confetti = new ConfettiPanel();
        layeredPane.add(confetti, JLayeredPane.PALETTE_LAYER);

        // Resize coordinator to adapt floating bounds
        addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                int w = getWidth();
                int h = getHeight();
                scorecardPanel.setBounds(0, 0, w, h);
                confetti.setBounds(0, 0, w, h);
            }
        });

        // Start Accuracy Animation
        progressRing.setProgress(accuracyRatio);

        ThemeManager.registerListener(newTheme -> {
            resultTitle.setForeground(ThemeManager.getTextPrimary());
            sub.setForeground(ThemeManager.getAccentColor());
            revalidate();
            repaint();
        });
    }

    private void triggerCelebrationIfHigh() {
        int totalCorrect = controller.getSession().getCorrectAnswersCount();
        int totalQuestions = controller.getQuestionsCount();
        float accuracy = (float) totalCorrect / totalQuestions;
        
        if (accuracy >= 0.7f) {
            SwingUtilities.invokeLater(() -> confetti.startCelebration());
        }
    }

    private void stopCelebration() {
        if (confetti != null) {
            confetti.stopCelebration();
        }
    }

    private JPanel createStatBubble(String title, String val, Color highlight) {
        GlassPanel p = new GlassPanel(12);
        p.setLayout(new GridBagLayout());
        p.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));

        JPanel wrap = new JPanel(new GridLayout(2, 1, 0, 2));
        wrap.setOpaque(false);

        JLabel tLbl = new JLabel(title.toUpperCase());
        tLbl.setFont(ThemeManager.getBodyFont(9).deriveFont(Font.BOLD));
        tLbl.setForeground(ThemeManager.getTextSecondary());
        tLbl.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel vLbl = new JLabel(val);
        vLbl.setFont(ThemeManager.getTitleFont(14));
        vLbl.setForeground(highlight);
        vLbl.setHorizontalAlignment(SwingConstants.CENTER);

        wrap.add(tLbl);
        wrap.add(vLbl);

        p.add(wrap);
        return p;
    }
}
