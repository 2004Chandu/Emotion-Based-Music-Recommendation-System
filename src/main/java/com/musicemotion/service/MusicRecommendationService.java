package com.musicemotion.service;

import com.musicemotion.model.Emotion;
import com.musicemotion.model.MusicTrack;
import java.util.*;
import java.io.BufferedReader;
import java.io.FileReader;

public class MusicRecommendationService {
    private Map<Emotion, List<MusicTrack>> emotionTrackMapping;

    public MusicRecommendationService() {
        emotionTrackMapping = new HashMap<>();
        loadMusicDatabase();
    }

    private void loadMusicDatabase() {
        String[] emotionFiles = {
            "resourses.music_database.Angry", 
            "resourses.music_database.Happy", 
            "angry_tracks.csv"
        };

        for (String filename : emotionFiles) {
            Emotion emotion = determineEmotionFromFilename(filename);
            List<MusicTrack> tracks = loadTracksFromFile(filename);
            emotionTrackMapping.put(emotion, tracks);
        }
    }

    private Emotion determineEmotionFromFilename(String filename) {
        if (filename.contains("happy")) return Emotion.HAPPY;
        if (filename.contains("sad")) return Emotion.SAD;
        if (filename.contains("angry")) return Emotion.ANGRY;
        return Emotion.NEUTRAL;
    }

    private List<MusicTrack> loadTracksFromFile(String filename) {
        List<MusicTrack> tracks = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] trackData = line.split(",");
                tracks.add(new MusicTrack(
                    trackData[0],  // Title
                    trackData[1],  // Artist
                    trackData[2]   // Spotify URL
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tracks;
    }

    public List<MusicTrack> recommendTracks(Emotion emotion) {
        List<MusicTrack> recommendedTracks = emotionTrackMapping.get(emotion);
        
        // Add some randomness to recommendations
        Collections.shuffle(recommendedTracks);
        
        // Return top 5 tracks
        return recommendedTracks.subList(0, Math.min(5, recommendedTracks.size()));
    }
}