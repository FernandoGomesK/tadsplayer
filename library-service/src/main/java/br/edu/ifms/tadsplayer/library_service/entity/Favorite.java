// Favorite.java
package br.edu.ifms.tadsplayer.library_service.entity;

import jakarta.persistence.*;

@Entity
public class Favorite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long trackId;

    public Favorite() {}

    public Favorite(Long userId, Long trackId) {
        this.userId = userId;
        this.trackId = trackId;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getTrackId() { return trackId; }
    public void setTrackId(Long trackId) { this.trackId = trackId; }
}