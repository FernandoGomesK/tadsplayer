package br.edu.ifms.tadsplayer.catalogue_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.ifms.tadsplayer.catalogue_service.entity.Track;

public interface TrackRepository extends JpaRepository<Track, Long> {

}