// FollowedArtist.java
package br.edu.ifms.tadsplayer.library_service.entity;

import jakarta.persistence.*;

@Entity
public class FollowedArtist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long artistId;

    public FollowedArtist() {}

    public FollowedArtist(Long userId, Long artistId) {
        this.userId = userId;
        this.artistId = artistId;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getArtistId() { return artistId; }
    public void setArtistId(Long artistId) { this.artistId = artistId; }
}