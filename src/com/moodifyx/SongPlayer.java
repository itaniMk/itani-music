package com.moodifyx;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class SongPlayer {
    private static Clip clip;
    private static Long currentFrame;

    public static void play(String filePath) {
        try {
            if (clip != null && clip.isRunning()) {
                clip.stop();
            }

            if (clip != null) {
                clip.close();
            }

            File audioFile = new File(filePath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.setMicrosecondPosition(0);
            clip.start();
            currentFrame = 0L;

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println("Could not play audio: " + e.getMessage());
        }
    }

    public static void pause() {
        if (clip != null && clip.isRunning()) {
            currentFrame = clip.getMicrosecondPosition();
            clip.stop();
        }
    }

    public static void resume() {
        if (clip != null && !clip.isRunning()) {
            clip.setMicrosecondPosition(currentFrame);
            clip.start();
        }
    }

    public static void stop() {
        if (clip != null) {
            clip.stop();
            clip.close();
            currentFrame = 0L;
        }
    }
}
