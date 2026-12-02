package br.edu.ifms.tadsplayer.catalogue_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.ifms.tadsplayer.catalogue_service.entity.Album;
import br.edu.ifms.tadsplayer.catalogue_service.entity.Artist;
import br.edu.ifms.tadsplayer.catalogue_service.repository.AlbumRepository;
import br.edu.ifms.tadsplayer.catalogue_service.repository.ArtistRepository;

@Service
public class AlbumService {

    private final AlbumRepository repository;
    private final ArtistRepository artistRepository;

    public AlbumService(AlbumRepository repository, ArtistRepository artistRepository) {
        this.repository = repository;
        this.artistRepository = artistRepository;
    }

    public List<Album> listar() {
        return repository.findAll();
    }

    public Album buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Album cadastrar(Album album) {
        if (album.getArtist() == null || album.getArtist().getId() == null) {
            return null;
        }

        Artist artist = artistRepository.findById(album.getArtist().getId()).orElse(null);

        if (artist == null) {
            return null;
        }

        album.setArtist(artist);
        return repository.save(album);
    }

    public Album atualizar(Long id, Album dados) {
        Album album = buscarPorId(id);

        if (album == null) {
            return null;
        }

        if (dados.getArtist() == null || dados.getArtist().getId() == null) {
            return null;
        }

        Artist artist = artistRepository.findById(dados.getArtist().getId()).orElse(null);

        if (artist == null) {
            return null;
        }

        album.setTitle(dados.getTitle());
        album.setReleaseYear(dados.getReleaseYear());
        album.setArtist(artist);

        return repository.save(album);
    }

    public boolean excluir(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}