package br.edu.ifms.tadsplayer.catalogue_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.ifms.tadsplayer.catalogue_service.entity.Artist;
import br.edu.ifms.tadsplayer.catalogue_service.repository.ArtistRepository;

@Service
public class ArtistService {

    private final ArtistRepository repository;

    public ArtistService(ArtistRepository repository) {
        this.repository = repository;
    }

    public List<Artist> listar() {
        return repository.findAll();
    }

    public Artist buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Artist cadastrar(Artist artist) {
        return repository.save(artist);
    }

    public Artist atualizar(Long id, Artist dados) {
        Artist artist = buscarPorId(id);

        if (artist == null) {
            return null;
        }

        artist.setName(dados.getName());

        return repository.save(artist);
    }

    public boolean excluir(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}