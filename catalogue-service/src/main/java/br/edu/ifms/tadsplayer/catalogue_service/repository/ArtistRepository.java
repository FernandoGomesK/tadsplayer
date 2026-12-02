package br.edu.ifms.tadsplayer.catalogue_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.ifms.tadsplayer.catalogue_service.entity.Artist;

public interface ArtistRepository extends JpaRepository<Artist, Long> {

}