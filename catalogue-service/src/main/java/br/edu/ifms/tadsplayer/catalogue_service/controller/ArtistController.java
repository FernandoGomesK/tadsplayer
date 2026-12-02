package br.edu.ifms.tadsplayer.catalogue_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.edu.ifms.tadsplayer.catalogue_service.entity.Artist;
import br.edu.ifms.tadsplayer.catalogue_service.service.ArtistService;

@RestController
@RequestMapping("/artists")
public class ArtistController {

    private final ArtistService service;

    public ArtistController(ArtistService service) {
        this.service = service;
    }

    @GetMapping
    public List<Artist> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Artist> buscarPorId(@PathVariable Long id) {
        Artist artist = service.buscarPorId(id);

        if (artist == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(artist);
    }

    @PostMapping
    public ResponseEntity<Artist> cadastrar(@RequestBody Artist artist) {
        Artist novo = service.cadastrar(artist);
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Artist> atualizar(
            @PathVariable Long id,
            @RequestBody Artist dados) {

        Artist atualizado = service.atualizar(id, dados);

        if (atualizado == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (!service.excluir(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}