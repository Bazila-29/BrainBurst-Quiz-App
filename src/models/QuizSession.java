package models;

import java.util.ArrayList;
import java.util.List;

public class QuizSession {
    private String username;
    private String topic;
    private String difficulty;
    private int currentQuestionIndex;
    private int score;
    private int streak;
    private int maxStreak;
    private int correctAnswersCount;
    private int wrongAnswersCount;
    private boolean lifelineUsed;
    private List<Integer> selectedAnswers;

    public QuizSession(String username, String topic, String difficulty) {
        this.username = username;
        this.topic = topic;
        this.difficulty = difficulty;
        this.currentQuestionIndex = 0;
        this.score = 0;
        this.streak = 0;
        this.maxStreak = 0;
        this.correctAnswersCount = 0;
        this.wrongAnswersCount = 0;
        this.lifelineUsed = false;
        this.selectedAnswers = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public String getTopic() {
        return topic;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public int getCurrentQuestionIndex() {
        return currentQuestionIndex;
    }

    public void incrementQuestionIndex() {
        this.currentQuestionIndex++;
    }

    public int getScore() {
        return score;
    }

    public void addScore(int points) {
        this.score += points;
    }

    public int getStreak() {
        return streak;
    }

    public void incrementStreak() {
        this.streak++;
        if (this.streak > this.maxStreak) {
            this.maxStreak = this.streak;
        }
    }

    public void resetStreak() {
        this.streak = 0;
    }

    public int getMaxStreak() {
        return maxStreak;
    }

    public int getCorrectAnswersCount() {
        return correctAnswersCount;
    }

    public void incrementCorrectAnswers() {
        this.correctAnswersCount++;
    }

    public int getWrongAnswersCount() {
        return wrongAnswersCount;
    }

    public void incrementWrongAnswers() {
        this.wrongAnswersCount++;
    }

    public boolean isLifelineUsed() {
        return lifelineUsed;
    }

    public void useLifeline() {
        this.lifelineUsed = true;
    }

    public List<Integer> getSelectedAnswers() {
        return selectedAnswers;
    }

    public void recordAnswer(int selectedOptionIndex) {
        selectedAnswers.add(selectedOptionIndex);
    }
}
