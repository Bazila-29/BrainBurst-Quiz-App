package logic;

import models.Question;
import models.QuizSession;
import assets.SoundManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class QuizController {
    private final QuizSession session;
    private final List<Question> questions;
    private final Random random = new Random();

    public QuizController(String username, String topic, String difficulty) {
        this.session = new QuizSession(username, topic, difficulty);
        this.questions = QuestionBank.getQuestions(topic, difficulty);
    }

    public QuizSession getSession() {
        return session;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public Question getCurrentQuestion() {
        if (isQuizOver()) return null;
        return questions.get(session.getCurrentQuestionIndex());
    }

    /**
     * Submits an answer choice for the current question.
     * @param selectedOptionIndex The chosen option index (0-3). Pass -1 for a skipped/timeout answer.
     * @return boolean True if the answer was correct, False otherwise.
     */
    public boolean submitAnswer(int selectedOptionIndex) {
        if (isQuizOver()) return false;

        Question currentQ = getCurrentQuestion();
        boolean isCorrect = (selectedOptionIndex == currentQ.getCorrectAnswerIndex());
        
        session.recordAnswer(selectedOptionIndex);

        if (isCorrect) {
            session.incrementCorrectAnswers();
            session.incrementStreak();
            
            // Calculate score: Base 100 + streak bonus (25 * streak level)
            int pointsEarned = 100 + (25 * Math.min(4, session.getStreak() - 1));
            session.addScore(pointsEarned);
            
            SoundManager.playCorrect();
        } else {
            session.incrementWrongAnswers();
            session.resetStreak();
            
            SoundManager.playWrong();
        }

        session.incrementQuestionIndex();
        return isCorrect;
    }

    public boolean isQuizOver() {
        return session.getCurrentQuestionIndex() >= questions.size();
    }

    public int getQuestionsCount() {
        return questions.size();
    }

    /**
     * Applies the 50/50 lifeline on the current question.
     * Selects exactly 2 wrong options to hide.
     * @return int[] Array of two option indices to disable, or null if lifeline is already used.
     */
    public int[] apply5050() {
        if (session.isLifelineUsed() || isQuizOver()) {
            return null;
        }

        session.useLifeline();
        Question currentQ = getCurrentQuestion();
        int correctIdx = currentQ.getCorrectAnswerIndex();

        // Gather all wrong option indices
        List<Integer> wrongIndices = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            if (i != correctIdx) {
                wrongIndices.add(i);
            }
        }

        // Randomly select 2 wrong options to hide
        int firstToHide = wrongIndices.remove(random.nextInt(wrongIndices.size()));
        int secondToHide = wrongIndices.remove(random.nextInt(wrongIndices.size()));

        return new int[]{firstToHide, secondToHide};
    }
}
