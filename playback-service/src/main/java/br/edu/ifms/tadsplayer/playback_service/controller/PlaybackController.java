// PlaybackController.java
package br.edu.ifms.tadsplayer.playback_service.controller;

import br.edu.ifms.tadsplayer.playback_service.dto.PlayRequestDTO;
import br.edu.ifms.tadsplayer.playback_service.entity.PlaybackHistory;
import br.edu.ifms.tadsplayer.playback_service.service.PlaybackService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/playback")
public class PlaybackController {

    private final PlaybackService service;

    public PlaybackController(PlaybackService service) {
        this.service = service;
    }

    @PostMapping("/play")
    public ResponseEntity<?> play(@RequestBody PlayRequestDTO request) {
        try {
            PlaybackHistory history = service.registrarPlay(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(history);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", e.getMessage()));
        }
    }

    @GetMapping("/history/{userId}")
    public List<PlaybackHistory> history(@PathVariable Long userId) {
        return service.ultimas15PorUsuario(userId);
    }

    @GetMapping("/stats/{trackId}")
    public Map<String, Object> stats(@PathVariable Long trackId) {
        return Map.of("trackId", trackId, "totalPlays", service.totalReproducoes(trackId));
    }
}