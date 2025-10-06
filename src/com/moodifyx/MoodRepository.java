package com.moodifyx;

import java.util.*;

public class MoodRepository {
    private Map<String, List<Song>> moodMap;

    public MoodRepository() {
        moodMap = new HashMap<>();

        moodMap.put("happy", List.of(
            new Song("Happy 1", "music/happy1.wav"),
            new Song("Happy 2", "music/happy2.wav"),
            new Song("Happy 3", "music/happy3.wav"),
            new Song("Happy 4", "music/happy4.wav"),
            new Song("Happy 5", "music/happy5.wav"),
            new Song("Happy 6", "music/happy6.wav"),
            new Song("Happy 7", "music/happy7.wav")
        ));

        moodMap.put("sad", List.of(
            new Song("Sad 1", "music/sad1.wav"),
            new Song("Sad 2", "music/sad2.wav"),
            new Song("Sad 3", "music/sad3.wav"),
            new Song("Sad 4", "music/sad4.wav"),
            new Song("Sad 5", "music/sad5.wav"),
            new Song("Sad 6", "music/sad6.wav"),
            new Song("Sad 7", "music/sad7.wav"),
            new Song("Sad 8", "music/sad8.wav")
        ));

        moodMap.put("chill", List.of(
            new Song("Chill 1", "music/chill1.wav"),
            new Song("Chill 2", "music/chill2.wav"),
            new Song("Chill 3", "music/chill3.wav"),
            new Song("Chill 4", "music/chill4.wav"),
            new Song("Chill 5", "music/chill5.wav"),
            new Song("Chill 6", "music/chill6.wav")
        ));

        moodMap.put("angry", List.of(
            new Song("Angry 1", "music/angry1.wav"),
            new Song("Angry 2", "music/angry2.wav"),
            new Song("Angry 3", "music/angry3.wav"),
            new Song("Angry 4", "music/angry4.wav"),
            new Song("Angry 5", "music/angry5.wav")
        ));
    }

    public List<Song> getSongsForMood(String mood) {
        return moodMap.getOrDefault(mood.toLowerCase(), List.of());
    }
}
