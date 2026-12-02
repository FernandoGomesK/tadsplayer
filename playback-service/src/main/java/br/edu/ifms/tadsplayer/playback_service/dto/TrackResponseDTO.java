// TrackResponseDTO.java (espelha exatamente o JSON de Track.java dela)
package br.edu.ifms.tadsplayer.playback_service.dto;

public record TrackResponseDTO(Long id, String title, Integer duration, Object album) {}