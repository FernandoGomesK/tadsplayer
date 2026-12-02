package br.edu.ifms.tadsplayer.playback_service.repository;

import br.edu.ifms.tadsplayer.playback_service.entity.PlaybackHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PlaybackHistoryRepository extends JpaRepository<PlaybackHistory, Long> {
    List<PlaybackHistory> findTop15ByUserIdOrderByPlayedAtDesc(Long userId);
    long countByTrackId(Long trackId);
}