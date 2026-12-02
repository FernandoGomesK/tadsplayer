// Playlist.java
package br.edu.ifms.tadsplayer.library_service.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Playlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Long userId;
    private Boolean isPublic = true;

    @ElementCollection
    private List<Long> trackIds = new ArrayList<>();

    public Playlist() {}

    public Playlist(String name, Long userId, Boolean isPublic) {
        this.name = name;
        this.userId = userId;
        this.isPublic = isPublic != null ? isPublic : true;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Boolean getIsPublic() { return isPublic; }
    public void setIsPublic(Boolean isPublic) { this.isPublic = isPublic; }
    public List<Long> getTrackIds() { return trackIds; }
    public void setTrackIds(List<Long> trackIds) { this.trackIds = trackIds; }
}