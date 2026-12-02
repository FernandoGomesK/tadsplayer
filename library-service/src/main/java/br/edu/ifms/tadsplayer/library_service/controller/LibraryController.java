// LibraryController.java
package br.edu.ifms.tadsplayer.library_service.controller;

import br.edu.ifms.tadsplayer.library_service.dto.*;
import br.edu.ifms.tadsplayer.library_service.entity.*;
import br.edu.ifms.tadsplayer.library_service.service.LibraryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class LibraryController {

    private final LibraryService service;

    public LibraryController(LibraryService service) {
        this.service = service;
    }

    @PostMapping("/playlists")
    public ResponseEntity<Playlist> criar(@RequestBody CreatePlaylistDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criarPlaylist(dto));
    }

    @GetMapping("/playlists/{id}")
    public ResponseEntity<?> buscar(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.detalharPlaylist(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        }
    }

    @PostMapping("/playlists/{id}/tracks")
    public ResponseEntity<?> adicionarMusica(@PathVariable Long id, @RequestBody TrackIdRequestDTO dto) {
        try {
            return ResponseEntity.ok(service.adicionarMusica(id, dto.trackId()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        }
    }

    @DeleteMapping("/playlists/{id}/tracks/{trackId}")
    public ResponseEntity<?> removerMusica(@PathVariable Long id, @PathVariable Long trackId) {
        try {
            return ResponseEntity.ok(service.removerMusica(id, trackId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        }
    }

    @PostMapping("/favorites")
    public ResponseEntity<?> curtir(@RequestBody TrackIdRequestDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.curtirMusica(dto));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        }
    }

    @GetMapping("/users/{userId}/favorites")
    public List<Favorite> favoritos(@PathVariable Long userId) {
        return service.listarFavoritos(userId);
    }

    @PostMapping("/artists/follow")
    public ResponseEntity<FollowedArtist> seguir(@RequestBody FollowArtistDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.seguirArtista(dto));
    }

    @GetMapping("/users/{userId}/following")
    public List<FollowedArtist> seguindo(@PathVariable Long userId) {
        return service.listarSeguindo(userId);
    }
}