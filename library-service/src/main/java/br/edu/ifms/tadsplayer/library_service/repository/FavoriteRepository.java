// FavoriteRepository.java
package br.edu.ifms.tadsplayer.library_service.repository;

import br.edu.ifms.tadsplayer.library_service.entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    List<Favorite> findByUserId(Long userId);
}