package br.edu.ifms.tadsplayer.playback_service.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class PlaybackHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long trackId;
    private LocalDateTime playedAt;

    public PlaybackHistory() {}

    public PlaybackHistory(Long userId, Long trackId, LocalDateTime playedAt) {
        this.userId = userId;
        this.trackId = trackId;
        this.playedAt = playedAt;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getTrackId() { return trackId; }
    public void setTrackId(Long trackId) { this.trackId = trackId; }
    public LocalDateTime getPlayedAt() { return playedAt; }
    public void setPlayedAt(LocalDateTime playedAt) { this.playedAt = playedAt; }
}