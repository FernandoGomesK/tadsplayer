package br.edu.ifms.tadsplayer.catalogue_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.edu.ifms.tadsplayer.catalogue_service.entity.Track;
import br.edu.ifms.tadsplayer.catalogue_service.service.TrackService;

@RestController
@RequestMapping("/tracks")
public class TrackController {

    private final TrackService service;

    public TrackController(TrackService service) {
        this.service = service;
    }

    @GetMapping
    public List<Track> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Track> buscarPorId(@PathVariable Long id) {
        Track track = service.buscarPorId(id);

        if (track == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(track);
    }

    @PostMapping
    public ResponseEntity<Track> cadastrar(@RequestBody Track track) {
        Track novo = service.cadastrar(track);

        if (novo == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Track> atualizar(
            @PathVariable Long id,
            @RequestBody Track dados) {

        Track atualizado = service.atualizar(id, dados);

        if (atualizado == null) {
            return ResponseEntity.badRequest().build();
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