package br.edu.ifms.tadsplayer.catalogue_service.service;

import java.util.List;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import br.edu.ifms.tadsplayer.catalogue_service.entity.Album;
import br.edu.ifms.tadsplayer.catalogue_service.entity.Track;
import br.edu.ifms.tadsplayer.catalogue_service.repository.AlbumRepository;
import br.edu.ifms.tadsplayer.catalogue_service.repository.TrackRepository;

import java.util.Map;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
@Service
public class TrackService {

    private final TrackRepository repository;
    private final AlbumRepository albumRepository;

    public TrackService(TrackRepository repository, AlbumRepository albumRepository) {
        this.repository = repository;
        this.albumRepository = albumRepository;
    }

    public List<Track> listar() {
        return repository.findAll();
    }

    public Track buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Track cadastrar(Track track) {
        if (track.getAlbum() == null || track.getAlbum().getId() == null) {
            return null;
        }

        Album album = albumRepository.findById(track.getAlbum().getId()).orElse(null);

        if (album == null) {
            return null;
        }

        track.setAlbum(album);

        return repository.save(track);
    }

    public Track atualizar(Long id, Track dados) {
        Track track = buscarPorId(id);

        if (track == null) {
            return null;
        }

        if (dados.getAlbum() == null || dados.getAlbum().getId() == null) {
            return null;
        }

        Album album = albumRepository.findById(dados.getAlbum().getId()).orElse(null);

        if (album == null) {
            return null;
        }

        track.setTitle(dados.getTitle());
        track.setDuration(dados.getDuration());
        track.setAlbum(album);

        return repository.save(track);
    }

    public boolean excluir(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }


    @RabbitListener(queues = "track.played.queue")
    public void incrementarPlayCount(Map<String, Object> evento) {
        if (evento != null && evento.get("trackId") != null) {
            Long trackId = ((Number) evento.get("trackId")).longValue();
            Track track = buscarPorId(trackId);
            if (track != null) {
                long atual = track.getPlayCount() != null ? track.getPlayCount() : 0L;
                track.setPlayCount(atual + 1);
                repository.save(track);
            }
        }
    }
}