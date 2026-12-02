// PlaylistRepository.java
package br.edu.ifms.tadsplayer.library_service.repository;

import br.edu.ifms.tadsplayer.library_service.entity.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
    List<Playlist> findByUserId(Long userId);
}