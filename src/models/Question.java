package models;

public class Question {
    private String questionText;
    private String[] options;
    private int correctAnswerIndex;
    private String topic;
    private String difficulty;

    public Question(String questionText, String[] options, int correctAnswerIndex, String topic, String difficulty) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswerIndex = correctAnswerIndex;
        this.topic = topic;
        this.difficulty = difficulty;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String[] getOptions() {
        return options;
    }

    public int getCorrectAnswerIndex() {
        return correctAnswerIndex;
    }

    public String getTopic() {
        return topic;
    }

    public String getDifficulty() {
        return difficulty;
    }
}
