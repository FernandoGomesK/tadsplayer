package br.edu.ifms.tadsplayer.catalogue_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.edu.ifms.tadsplayer.catalogue_service.entity.Album;
import br.edu.ifms.tadsplayer.catalogue_service.service.AlbumService;

@RestController
@RequestMapping("/albums")
public class AlbumController {

    private final AlbumService service;

    public AlbumController(AlbumService service) {
        this.service = service;
    }

    @GetMapping
    public List<Album> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Album> buscarPorId(@PathVariable Long id) {
        Album album = service.buscarPorId(id);

        if (album == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(album);
    }

    @PostMapping
    public ResponseEntity<Album> cadastrar(@RequestBody Album album) {
        Album novo = service.cadastrar(album);

        if (novo == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Album> atualizar(
            @PathVariable Long id,
            @RequestBody Album dados) {

        Album atualizado = service.atualizar(id, dados);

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