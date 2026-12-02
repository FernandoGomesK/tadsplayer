// PlaybackService.java
package br.edu.ifms.tadsplayer.playback_service.service;

import br.edu.ifms.tadsplayer.playback_service.config.RabbitMQConfig;
import br.edu.ifms.tadsplayer.playback_service.dto.*;
import br.edu.ifms.tadsplayer.playback_service.entity.PlaybackHistory;
import br.edu.ifms.tadsplayer.playback_service.repository.PlaybackHistoryRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PlaybackService {

    private final PlaybackHistoryRepository repository;
    private final RestClient catalogueClient;
    private final RabbitTemplate rabbitTemplate;

    public PlaybackService(PlaybackHistoryRepository repository,
                           RestClient catalogueClient,
                           RabbitTemplate rabbitTemplate) {
        this.repository = repository;
        this.catalogueClient = catalogueClient;
        this.rabbitTemplate = rabbitTemplate;
    }

    public PlaybackHistory registrarPlay(PlayRequestDTO request) {
        // 1. Comunicação Síncrona (RestClient): valida se a faixa existe no Catalogue
        try {
            catalogueClient.get()
                    .uri("/tracks/{id}", request.trackId())
                    .retrieve()
                    .body(TrackResponseDTO.class);
        } catch (RestClientResponseException e) {
            throw new IllegalArgumentException("Faixa não encontrada no catálogo: " + request.trackId());
        }

        // 2. Salva no banco próprio do Playback
        PlaybackHistory history = new PlaybackHistory(
                request.userId(),
                request.trackId(),
                LocalDateTime.now()
        );
        PlaybackHistory saved = repository.save(history);

        // 3. Comunicação Assíncrona (RabbitMQ): publica evento na fila
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.QUEUE_TRACK_PLAYED,
                new TrackPlayedEventDTO(request.trackId(), request.userId())
        );

        return saved;
    }

    public List<PlaybackHistory> ultimas15PorUsuario(Long userId) {
        return repository.findTop15ByUserIdOrderByPlayedAtDesc(userId);
    }

    public long totalReproducoes(Long trackId) {
        return repository.countByTrackId(trackId);
    }
}