package com.moodifyx;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Random;

public class MoodSelectorUI extends JFrame {
    private MoodRepository moodRepo = new MoodRepository();

    @SuppressWarnings("unused")
    public MoodSelectorUI() {
        setTitle("itani FM - MoodifyX");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(new BackgroundPanel());
        setLayout(null);

        JLabel title = new JLabel("🎧 Welcome to ITANI FM");
        title.setBounds(220, 40, 300, 40);
        title.setForeground(Color.BLUE);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        add(title);

        // Mood Dropdown
        JLabel moodLabel = new JLabel("Select your mood:");
        moodLabel.setBounds(100, 120, 150, 25);
        moodLabel.setForeground(Color.RED);
        add(moodLabel);

        String[] moods = {"happy", "sad", "chill", "angry"};
        JComboBox<String> moodDropdown = new JComboBox<>(moods);
        moodDropdown.setBounds(250, 120, 200, 30);
        add(moodDropdown);

        // Recommendation Dropdown
        JLabel recLabel = new JLabel("Recommendation:");
        recLabel.setBounds(100, 180, 150, 25);
        recLabel.setForeground(Color.RED);
        add(recLabel);

        String[] recs = {"Study Vibes", "Workout Boost", "Rainy Day", "Late Night Chill"};
        JComboBox<String> recDropdown = new JComboBox<>(recs);
        recDropdown.setBounds(250, 180, 200, 30);
        add(recDropdown);

        // Play Button
        JButton playButton = new JButton("Play 🎵");
        playButton.setBounds(220, 250, 120, 40);
        add(playButton);

        // Pause Button
        JButton pauseButton = new JButton("Pause ⏸");
        pauseButton.setBounds(350, 250, 120, 40);
        add(pauseButton);

        // Resume Button
        JButton resumeButton = new JButton("Resume ▶️");
        resumeButton.setBounds(480, 250, 120, 40);
        add(resumeButton);

        playButton.addActionListener(e -> {
            String selectedMood = (String) moodDropdown.getSelectedItem();
            List<Song> songs = moodRepo.getSongsForMood(selectedMood);

            if (!songs.isEmpty()) {
                Song randomSong = songs.get(new Random().nextInt(songs.size()));
                SongPlayer.play(randomSong.getFilePath());
                JOptionPane.showMessageDialog(this, "Now playing: " + randomSong.getTitle());
            } else {
                JOptionPane.showMessageDialog(this, "No songs available for this mood.");
            }
        });

        pauseButton.addActionListener(e -> SongPlayer.pause());

        resumeButton.addActionListener(e -> SongPlayer.resume());

        setVisible(true);
    }

    class BackgroundPanel extends JPanel {
        private Image backgroundImage;

        public BackgroundPanel() {
            try {
                backgroundImage = new ImageIcon("assets/background.jpg").getImage();
            } catch (Exception e) {
                System.out.println("Background image not found");
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null)
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
