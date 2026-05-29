package assets;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;

public class SoundManager {
    private static final int SAMPLE_RATE = 16000; // 16kHz audio sample rate for low latency
    private static boolean soundEnabled = true;

    public static void setSoundEnabled(boolean enabled) {
        soundEnabled = enabled;
    }

    public static boolean isSoundEnabled() {
        return soundEnabled;
    }

    public static void playClick() {
        playSynthTone(1000, 40, 0.4, "sine");
    }

    public static void playCorrect() {
        // Play a nice two-note harmonic ascending chime (C5 to E5)
        new Thread(() -> {
            playSynthTone(523.25, 120, 0.6, "sine"); // C5
            try { Thread.sleep(80); } catch (InterruptedException e) {}
            playSynthTone(659.25, 200, 0.6, "sine"); // E5
        }).start();
    }

    public static void playWrong() {
        // Play a descending saw-tooth buzzer tone
        playSynthTone(180, 250, 0.6, "sawtooth");
    }

    public static void playTick() {
        // High frequency tiny tick click for timer
        playSynthTone(1800, 8, 0.3, "sine");
    }

    public static void playTimeUp() {
        // Alarm buzzer sound
        new Thread(() -> {
            for (int i = 0; i < 2; i++) {
                playSynthTone(220, 150, 0.6, "sawtooth");
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        }).start();
    }

    private static void playSynthTone(double frequency, int durationMs, double volume, String waveType) {
        if (!soundEnabled) return;

        new Thread(() -> {
            try {
                int durationSamples = (int) (SAMPLE_RATE * (durationMs / 1000.0));
                byte[] buffer = new byte[durationSamples];

                for (int i = 0; i < durationSamples; i++) {
                    double time = i / (double) SAMPLE_RATE;
                    double angle = 2.0 * Math.PI * frequency * time;
                    double sampleValue = 0.0;

                    // Generate appropriate waveform
                    if ("sine".equalsIgnoreCase(waveType)) {
                        sampleValue = Math.sin(angle);
                    } else if ("sawtooth".equalsIgnoreCase(waveType)) {
                        sampleValue = 2.0 * (time * frequency - Math.floor(time * frequency + 0.5));
                    } else if ("triangle".equalsIgnoreCase(waveType)) {
                        sampleValue = 2.0 * Math.abs(2.0 * (time * frequency - Math.floor(time * frequency + 0.5))) - 1.0;
                    }

                    // Apply amplitude envelope to avoid pop/clicks at start and end
                    double envelope = 1.0;
                    int fadeSize = Math.min(200, durationSamples / 10);
                    if (i < fadeSize) {
                        envelope = (double) i / fadeSize;
                    } else if (i > durationSamples - fadeSize) {
                        envelope = (double) (durationSamples - i) / fadeSize;
                    }

                    // Convert to 8-bit PCM byte values scaled by volume
                    buffer[i] = (byte) (sampleValue * envelope * volume * 127);
                }

                // Standard mono, 8-bit, unsigned audio format
                AudioFormat format = new AudioFormat(SAMPLE_RATE, 8, 1, false, false);
                SourceDataLine line = AudioSystem.getSourceDataLine(format);
                line.open(format, 1024);
                line.start();
                line.write(buffer, 0, buffer.length);
                line.drain();
                line.close();
            } catch (Exception e) {
                // Silently catch audio errors (e.g. if no sound card is available)
            }
        }).start();
    }
}
