// TrackPlayedEventDTO.java (mensagem enviada para a fila RabbitMQ)
package br.edu.ifms.tadsplayer.playback_service.dto;

public record TrackPlayedEventDTO(Long trackId, Long userId) {}