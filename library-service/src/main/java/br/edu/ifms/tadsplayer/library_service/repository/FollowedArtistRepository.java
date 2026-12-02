// FollowedArtistRepository.java
package br.edu.ifms.tadsplayer.library_service.repository;

import br.edu.ifms.tadsplayer.library_service.entity.FollowedArtist;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FollowedArtistRepository extends JpaRepository<FollowedArtist, Long> {
    List<FollowedArtist> findByUserId(Long userId);
}