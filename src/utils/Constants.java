package utils;

public class Constants {
    // App Constants
    public static final String APP_NAME = "BrainBurst";
    public static final String DEVELOPER = "Bazila Khan";
    
    // Window Bounds
    public static final int DESKTOP_WIDTH = 1000;
    public static final int DESKTOP_HEIGHT = 700;
    
    public static final int MOBILE_WIDTH = 390;
    public static final int MOBILE_HEIGHT = 800;

    // Rules Text
    public static final String[] RULES = {
        "⚡ Timer: You have exactly 20 seconds to answer each question.",
        "⏰ Auto-Submit: If the timer reaches 0, it submits as blank and moves on.",
        "💡 50/50 Lifeline: You get ONE 50/50 lifeline per quiz. It removes 2 wrong options.",
        "🎯 Scoring: +100 points for every correct answer.",
        "🔥 Streaks: Answering consecutively awards a streak multiplier (+25 pts per level).",
        "❌ Penalty: Wrong or skipped answers break your current streak (0 points)."
    };
}
