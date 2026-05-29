package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

import java.util.ArrayList;
import java.util.List;
import ui.custom.GradientPanel;
import ui.custom.GlassPanel;
import ui.custom.RoundedButton;
import models.Question;
import logic.QuizController;
import assets.SoundManager;

public class QuizScreen extends GradientPanel {
    private final Main coordinator;
    private final QuizController controller;
    private final List<OptionButton> optionButtons = new ArrayList<>();
    
    private JLabel usernameLabel;
    private JLabel scoreLabel;
    private JLabel streakLabel;
    private JLabel progressTextLabel;
    private JLabel questionLabel;
    private RoundedButton lifelineBtn;
    
    // Timer System
    private Timer gameTimer;
    private int timeRemainingMs; // 20 seconds = 20000ms
    private static final int MAX_TIME_MS = 20000;
    private JComponent timerProgressBar;
    
    private boolean optionInteractionLocked = false;
    private GlassPanel questionCard;

    public QuizScreen(Main coordinator, String username, String topic, String difficulty) {
        this.coordinator = coordinator;
        this.controller = new QuizController(username, topic, difficulty);
        setLayout(new BorderLayout());
        initComponents();
        loadNextQuestion();
    }

    private void initComponents() {
        // North Panel: HUD Stats bar
        JPanel hudPanel = new JPanel(new BorderLayout());
        hudPanel.setOpaque(false);
        hudPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 5, 20));

        JPanel leftHud = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        leftHud.setOpaque(false);
        usernameLabel = new JLabel("👤 " + controller.getSession().getUsername());
        usernameLabel.setFont(ThemeManager.getBodyFont(13).deriveFont(Font.BOLD));
        usernameLabel.setForeground(ThemeManager.getTextPrimary());
        
        JLabel infoLabel = new JLabel("🎯 " + controller.getSession().getTopic() + " (" + controller.getSession().getDifficulty() + ")");
        infoLabel.setFont(ThemeManager.getBodyFont(12));
        infoLabel.setForeground(ThemeManager.getTextSecondary());
        
        leftHud.add(usernameLabel);
        leftHud.add(infoLabel);

        JPanel rightHud = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        rightHud.setOpaque(false);
        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(ThemeManager.getTitleFont(14));
        scoreLabel.setForeground(ThemeManager.getAccentColor());
        
        streakLabel = new JLabel("");
        streakLabel.setFont(ThemeManager.getBodyFont(12).deriveFont(Font.BOLD));
        streakLabel.setForeground(new Color(255, 150, 0)); // Streak orange
        
        rightHud.add(streakLabel);
        rightHud.add(scoreLabel);

        hudPanel.add(leftHud, BorderLayout.WEST);
        hudPanel.add(rightHud, BorderLayout.EAST);
        add(hudPanel, BorderLayout.NORTH);

        // Center card with Quiz board
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);

        questionCard = new GlassPanel(28);
        questionCard.setLayout(new BoxLayout(questionCard, BoxLayout.Y_AXIS));
        questionCard.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // Custom Timer Progress Bar component
        timerProgressBar = new JComponent() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int w = getWidth();
                int h = getHeight();
                
                // Track
                g2d.setColor(new Color(255, 255, 255, 15));
                g2d.fillRoundRect(0, 0, w, h, 6, 6);
                
                // Active bar
                float ratio = (float) timeRemainingMs / MAX_TIME_MS;
                int barWidth = (int) (w * ratio);
                
                // Smooth color warning (Emerald -> Orange -> Red)
                Color barColor = ThemeManager.getSuccessColor();
                if (ratio < 0.3f) {
                    barColor = ThemeManager.getErrorColor();
                } else if (ratio < 0.6f) {
                    barColor = new Color(245, 158, 11); // Warning Orange
                }
                
                g2d.setColor(barColor);
                g2d.fillRoundRect(0, 0, barWidth, h, 6, 6);
                g2d.dispose();
            }
        };
        timerProgressBar.setPreferredSize(new Dimension(360, 6));
        timerProgressBar.setMaximumSize(new Dimension(360, 6));
        timerProgressBar.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Progress Text indicator
        progressTextLabel = new JLabel("Question 1 of 10");
        progressTextLabel.setFont(ThemeManager.getBodyFont(11).deriveFont(Font.BOLD));
        progressTextLabel.setForeground(ThemeManager.getTextSecondary());
        progressTextLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Question display area
        questionLabel = new JLabel("<html><center>Fetching active question...</center></html>");
        questionLabel.setFont(ThemeManager.getTitleFont(16));
        questionLabel.setForeground(ThemeManager.getTextPrimary());
        questionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Wrap question inside standard sizing for mobile limits
        JPanel questionWrap = new JPanel(new BorderLayout());
        questionWrap.setOpaque(false);
        questionWrap.setMinimumSize(new Dimension(360, 80));
        questionWrap.setMaximumSize(new Dimension(360, 100));
        questionWrap.setPreferredSize(new Dimension(360, 80));
        questionWrap.add(questionLabel, BorderLayout.CENTER);

        // Option Choices Grid
        JPanel optionsPanel = new JPanel(new GridLayout(4, 1, 0, 10));
        optionsPanel.setOpaque(false);
        optionsPanel.setMaximumSize(new Dimension(360, 240));

        for (int i = 0; i < 4; i++) {
            OptionButton opt = new OptionButton(i);
            optionButtons.add(opt);
            optionsPanel.add(opt);
        }

        // Action Toolbar
        JPanel actionToolbar = new JPanel(new BorderLayout());
        actionToolbar.setOpaque(false);
        actionToolbar.setMaximumSize(new Dimension(360, 40));

        lifelineBtn = new RoundedButton("💡 50/50");
        lifelineBtn.setPreferredSize(new Dimension(100, 36));
        lifelineBtn.setCornerRadius(12);
        lifelineBtn.setCustomColors(new Color(255, 200, 50, 40), new Color(255, 200, 50, 70));
        lifelineBtn.setFont(ThemeManager.getBodyFont(12).deriveFont(Font.BOLD));
        lifelineBtn.addActionListener(e -> handleLifeline());

        RoundedButton skipBtn = new RoundedButton("Skip ⏭️");
        skipBtn.setPreferredSize(new Dimension(100, 36));
        skipBtn.setCornerRadius(12);
        skipBtn.setFont(ThemeManager.getBodyFont(12).deriveFont(Font.BOLD));
        skipBtn.setCustomColors(new Color(255, 255, 255, 12), new Color(255, 255, 255, 30));
        skipBtn.addActionListener(e -> {
            SoundManager.playClick();
            handleTimeoutOrSkip();
        });

        actionToolbar.add(lifelineBtn, BorderLayout.WEST);
        actionToolbar.add(skipBtn, BorderLayout.EAST);

        // Assemble card elements
        questionCard.add(progressTextLabel);
        questionCard.add(Box.createVerticalStrut(8));
        questionCard.add(timerProgressBar);
        questionCard.add(Box.createVerticalStrut(15));
        questionCard.add(questionWrap);
        questionCard.add(Box.createVerticalStrut(15));
        questionCard.add(optionsPanel);
        questionCard.add(Box.createVerticalStrut(20));
        questionCard.add(actionToolbar);

        questionCard.setMaximumSize(new Dimension(420, 540));
        questionCard.setPreferredSize(new Dimension(420, 540));

        centerWrapper.add(questionCard);
        add(centerWrapper, BorderLayout.CENTER);

        // Setup ticking Timer thread (every 25ms for high visual fluid bar movement!)
        timeRemainingMs = MAX_TIME_MS;
        gameTimer = new Timer(25, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (optionInteractionLocked) return;
                
                timeRemainingMs -= 25;
                
                // Play ticks in last 5 seconds
                if (timeRemainingMs <= 5000 && timeRemainingMs % 1000 == 0 && timeRemainingMs > 0) {
                    SoundManager.playTick();
                }

                if (timeRemainingMs <= 0) {
                    timeRemainingMs = 0;
                    gameTimer.stop();
                    SoundManager.playTimeUp();
                    handleTimeoutOrSkip();
                }
                timerProgressBar.repaint();
            }
        });
        gameTimer.start();

        ThemeManager.registerListener(newTheme -> {
            usernameLabel.setForeground(ThemeManager.getTextPrimary());
            scoreLabel.setForeground(ThemeManager.getAccentColor());
            progressTextLabel.setForeground(ThemeManager.getTextSecondary());
            questionLabel.setForeground(ThemeManager.getTextPrimary());
            revalidate();
            repaint();
        });
    }

    private void loadNextQuestion() {
        if (controller.isQuizOver()) {
            gameTimer.stop();
            coordinator.showResult(controller);
            return;
        }

        optionInteractionLocked = false;
        Question q = controller.getCurrentQuestion();
        
        // Update stats HUD
        int qNum = controller.getSession().getCurrentQuestionIndex() + 1;
        progressTextLabel.setText("QUESTION " + qNum + " OF " + controller.getQuestionsCount());
        scoreLabel.setText("Score: " + controller.getSession().getScore());
        
        int streak = controller.getSession().getStreak();
        if (streak > 0) {
            streakLabel.setText("🔥 Streak: " + streak);
        } else {
            streakLabel.setText("");
        }

        // Display question text
        questionLabel.setText("<html><center>" + q.getQuestionText() + "</center></html>");

        // Load option strings
        String[] options = q.getOptions();
        for (int i = 0; i < 4; i++) {
            optionButtons.get(i).setText(options[i]);
            optionButtons.get(i).resetButtonState();
        }

        // Reset timer
        timeRemainingMs = MAX_TIME_MS;
        timerProgressBar.repaint();
        gameTimer.start();
    }

    private void handleOptionSelected(int optIdx) {
        if (optionInteractionLocked) return;
        optionInteractionLocked = true;
        gameTimer.stop();

        Question currentQ = controller.getCurrentQuestion();
        int correctIdx = currentQ.getCorrectAnswerIndex();
        boolean correct = controller.submitAnswer(optIdx);

        // Highlight visual feedback
        for (int i = 0; i < 4; i++) {
            OptionButton btn = optionButtons.get(i);
            if (i == correctIdx) {
                btn.setRevealState(true, true); // Visual green success highlight
            } else if (i == optIdx) {
                btn.setRevealState(true, false); // Visual red error highlight
            } else {
                btn.setEnabled(false); // Dim other non-selected options
            }
        }

        // Wait 1200ms before sliding to next question
        Timer delayTransition = new Timer(1200, e -> {
            loadNextQuestion();
            ((Timer) e.getSource()).stop();
        });
        delayTransition.start();
    }

    private void handleTimeoutOrSkip() {
        if (optionInteractionLocked) return;
        optionInteractionLocked = true;
        gameTimer.stop();

        // Submit timeout/skip answer as -1
        Question currentQ = controller.getCurrentQuestion();
        int correctIdx = currentQ.getCorrectAnswerIndex();
        controller.submitAnswer(-1);

        // Highlight correct option in green, others locked
        for (int i = 0; i < 4; i++) {
            OptionButton btn = optionButtons.get(i);
            if (i == correctIdx) {
                btn.setRevealState(true, true);
            } else {
                btn.setEnabled(false);
            }
        }

        Timer delayTransition = new Timer(1200, e -> {
            loadNextQuestion();
            ((Timer) e.getSource()).stop();
        });
        delayTransition.start();
    }

    private void handleLifeline() {
        if (controller.getSession().isLifelineUsed()) return;
        
        SoundManager.playClick();
        int[] wrongOptsToHide = controller.apply5050();
        if (wrongOptsToHide != null) {
            for (int idx : wrongOptsToHide) {
                optionButtons.get(idx).setVisible(false);
            }
            lifelineBtn.setEnabled(false);
            lifelineBtn.setText("💡 Used");
            // Glass dialog bubble showing lifeline notice
            showGlassBubbleNotice("50/50 lifeline active! Two incorrect options removed.");
        }
    }

    private void showGlassBubbleNotice(String text) {
        // A temporary small overlay notification floating at the bottom
        JWindow notice = new JWindow(SwingUtilities.getWindowAncestor(this));
        notice.setSize(320, 42);
        notice.setLocationRelativeTo(this);
        // Position slightly lower than center
        Point location = notice.getLocation();
        notice.setLocation(location.x, location.y + 180);
        
        GlassPanel glass = new GlassPanel(16);
        glass.setLayout(new GridBagLayout());
        JLabel label = new JLabel(text);
        label.setFont(ThemeManager.getBodyFont(11).deriveFont(Font.BOLD));
        label.setForeground(ThemeManager.getAccentColor());
        glass.add(label);
        
        notice.setContentPane(glass);
        notice.setBackground(new Color(0, 0, 0, 0));
        notice.setVisible(true);
        
        Timer timer = new Timer(1500, e -> {
            notice.dispose();
            ((Timer) e.getSource()).stop();
        });
        timer.start();
    }

    public void cleanup() {
        if (gameTimer != null) {
            gameTimer.stop();
        }
    }

    // --- Option Choice Button inner component ---
    private class OptionButton extends JButton {
        private final int optionIndex;
        private boolean isRevealed = false;
        private boolean isCorrectChoice = false;
        private float hoverProgress = 0f;
        
        private final Timer hoverTimer = new Timer(15, e -> {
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

        OptionButton(int index) {
            this.optionIndex = index;
            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setFont(ThemeManager.getBodyFont(13));
            setForeground(ThemeManager.getTextPrimary());
            setHorizontalAlignment(SwingConstants.LEFT);
            setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 16));
            
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    if (optionInteractionLocked) return;
                    if (!hoverTimer.isRunning()) hoverTimer.start();
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    if (optionInteractionLocked) return;
                    if (!hoverTimer.isRunning()) hoverTimer.start();
                }
            });

            addActionListener(e -> handleOptionSelected(optionIndex));
        }

        void resetButtonState() {
            this.isRevealed = false;
            this.isCorrectChoice = false;
            this.hoverProgress = 0f;
            setEnabled(true);
            setVisible(true);
            repaint();
        }

        void setRevealState(boolean revealed, boolean correct) {
            this.isRevealed = revealed;
            this.isCorrectChoice = correct;
            setEnabled(true); // Ensure enabled to show colors clearly
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            Color bg;
            Color border;

            if (isRevealed) {
                if (isCorrectChoice) {
                    bg = ThemeManager.getSuccessColor(); // Beautiful bright green
                    border = ThemeManager.getSuccessColor();
                } else {
                    bg = ThemeManager.getErrorColor(); // Beautiful soft red
                    border = ThemeManager.getErrorColor();
                }
            } else {
                bg = ThemeManager.getCardBg();
                // Glow border on hover
                Color baseBorder = ThemeManager.getPanelBorder();
                Color accent = ThemeManager.getAccentColor();
                if (hoverProgress > 0.01f && !optionInteractionLocked) {
                    int r = (int) (baseBorder.getRed() + hoverProgress * (accent.getRed() - baseBorder.getRed()));
                    int gr = (int) (baseBorder.getGreen() + hoverProgress * (accent.getGreen() - baseBorder.getGreen()));
                    int b = (int) (baseBorder.getBlue() + hoverProgress * (accent.getBlue() - baseBorder.getBlue()));
                    int a = (int) (baseBorder.getAlpha() + hoverProgress * (180 - baseBorder.getAlpha()));
                    border = new Color(r, gr, b, a);
                    g2d.setStroke(new BasicStroke(1.5f));
                } else {
                    border = baseBorder;
                    g2d.setStroke(new BasicStroke(1.2f));
                }
            }

            // Fill card
            g2d.setColor(bg);
            g2d.fillRoundRect(0, 0, w - 1, h - 1, 14, 14);

            // Draw border
            g2d.setColor(border);
            g2d.drawRoundRect(0, 0, w - 1, h - 1, 14, 14);

            // Draw option text
            if (isRevealed) {
                g2d.setColor(Color.WHITE);
            } else {
                g2d.setColor(ThemeManager.getTextPrimary());
            }
            g2d.setFont(getFont());

            java.awt.FontMetrics fm = g2d.getFontMetrics();
            java.awt.geom.Rectangle2D r = fm.getStringBounds(getText(), g2d);
            int tx = 20;
            // Center text vertically
            int ty = (h - (int) r.getHeight()) / 2 + fm.getAscent();
            
            // Auto wrap / truncate text for mobile screens
            String txt = getText();
            if (w < 280 && txt.length() > 36) {
                txt = txt.substring(0, 33) + "...";
            }
            g2d.drawString(txt, tx, ty);

            g2d.dispose();
        }
    }
}
