# BrainBurst: Premium Java Quiz Application

**BrainBurst** is a modern, production-quality desktop Quiz Application engineered entirely in native Java. It features custom-painted Swing 2D graphics, a frosted glass overlay system (glassmorphism), dynamically cyclable styling themes, interactive particle physics animations (falling confetti celebration), and programmatically synthesized real-time sound effects.

The project is structured with native Eclipse configuration keys (`.project` and `.classpath`) and has **zero third-party dependencies**, guaranteeing instant import, compilation, and execution on any standard Java environment and Eclipse IDE configuration.

---

## Key Features

1. **🎨 Dynamic Color Themes**: Switch instantly between four vibrant, pre-curated color systems via the top-right button:
   - **Cyberpunk (Default)**: Bright neon-purples, cyans, and deep-space backgrounds.
   - **Ocean Breeze**: Clean, bright light mode with soft teals and oceanic blues.
   - **Forest Emerald**: Elegant, rustic nature mode with rich olive, gold, and mint details.
   - **Sunset Crimson**: Fiery, warm palette with dark burgundy panels and amber coral.
2. **📱 Simulated Mobile view**: Toggle desktop view (1000x700) or an emulated smartphone interface (390x800) containing custom status bars (mocking battery, Wi-Fi, clock), sensor notches, and bottom home indicators.
3. **🎹 Synthetic Audio**: programmatically generates pure sound waves (chimes, buzzer, timer ticks, alarm) using Java's built-in sound synthesizers—eliminating resource-loading asset breakages when importing.
4. **🎈 Particle Confetti**: Triggers automated Newtonian gravity and air friction particle physics simulations on score achievements >= 70%.
5. **🧠 180 Shuffled Questions**: Features 10 unique, fully researched multiple-choice questions across 6 core subjects (Java, Python, AI/ML, DBMS, Operating Systems, General Knowledge) for Easy, Medium, and Hard difficulties.
6. **🔥 Gamified Scoring**: Increments streak multipliers for consecutive correct answers, adding scoring multipliers (+25 points per level up) to reward consistency.
7. **💡 50/50 Lifeline**: Prunes exactly two incorrect choices on a question (available once per quiz session).

---

## Project Structure

```
BrainBurst/
├── .project                   # Eclipse Project Descriptor
├── .classpath                 # Eclipse Java Build Path Configuration
├── README.md                  # System Documentation & Guide
└── src/
    ├── Main.java              # Standard root delegator launcher (Target runner)
    ├── assets/
    │   └── SoundManager.java  # Real-time audio waveform generator (Sine/Sawtooth synth)
    ├── logic/
    │   ├── QuestionBank.java  # Database of 180 questions with shuffler algorithms
    │   └── QuizController.java # Central game-loop manager, scoring, and lifelines
    ├── models/
    │   ├── Question.java      # Question model data structure
    │   └── QuizSession.java   # Active state model (scores, streaks, answers)
    ├── utils/
    │   └── Constants.java     # Dimensions, instruction text, and credentials
    └── ui/
        ├── Main.java          # Actual Swing Frame coordinator (Notch and mobile bezel)
        ├── ThemeManager.java  # Color pallets and typography selectors
        ├── WelcomeScreen.java # Profile setup portal with glass modal alerts
        ├── RulesScreen.java   # Instruction booklet view
        ├── TopicSelectionScreen.java # Responsive card grid with border glows
        ├── DifficultySelectionScreen.java # Color-coded card selector
        ├── QuizScreen.java    # Question dashboard with linear bar timer
        ├── ResultScreen.java  # Scorecard with sweep circle progress & confetti
        ├── AboutScreen.java   # Creator credits panel ("Made by Bazila Khan")
        └── custom/
            ├── GradientPanel.java      # Vector background gradient paint canvas
            ├── GlassPanel.java         #Frosted semi-transparent rounded panels
            ├── RoundedButton.java      # Interactive button with linear fade timer
            ├── CircularProgressBar.java # Scorecard sweep accuracy indicator
            └── ConfettiPanel.java      # celebrational falling ribbon particles
```

---

## 🛠️ Step-by-Step Eclipse Setup Instructions

### Prerequisites
- Make sure you have **Eclipse IDE** (Eclipse IDE for Java Developers) installed.
- Ensure **Java JDK 8** or higher is installed and active on your system.

### 1. Import Project into Eclipse
1. Launch **Eclipse IDE**.
2. Click **File** in the top menu bar, and choose **Import...**
3. Expand the **General** folder, select **Existing Projects into Workspace**, and click **Next >**.
4. In the **Select root directory:** field, click **Browse...** and navigate to the `BrainBurst` folder location:
   `c:\Users\ASUS\..\mini-projects\BrainBurst`
5. Eclipse will automatically scan and detect the project named **BrainBurst** (checkbox active).
6. Click **Finish**. The project is now fully imported and compiles automatically!

### 2. Run the Application in Eclipse
1. In the **Package Explorer** sidebar on the left, expand the **BrainBurst** project node.
2. Expand the `src` folder.
3. Locate **Main.java** (the class directly inside the default package).
4. **Right-click** on `Main.java` and choose **Run As** > **Java Application**.
5. The beautiful **BrainBurst** window will instantly open on your desktop!

---

## Software Engineering Architecture Details

### Object-Oriented Principles Used
- **Encapsulation**: Models (`Question`, `QuizSession`) manage internal state data, offering read/write limits via explicit getter/setter channels.
- **Single Responsibility (SRP)**: Decentralized operations. Graphics do not manage data, and question parsers do not compute ticking timers.
- **Observer Pattern**: Views implement a custom `ThemeChangeListener` hook. When the Theme Switcher triggers, all open panels listen and re-render their graphics color grids instantly.
- **Newtonian Animation Physics**: Confetti flakes simulate vertical acceleration (gravity), horizontal drag (wind friction), and angular momentum (rotational speeds) using high-frequency repaint loops.
- **Asynchronous Audio Threading**: Audio synthesis runs in dedicated background thread workers so that playbacks never trigger lock-ups or stuttering in the main Swing rendering thread.

---

## Credits

Designed, developed and customized by **Bazila Khan** as a premier college engineering demonstration and portfolio highlight.

*Copyright © 2026. All rights reserved.*
