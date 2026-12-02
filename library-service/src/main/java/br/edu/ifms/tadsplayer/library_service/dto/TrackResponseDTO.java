// TrackResponseDTO.java
package br.edu.ifms.tadsplayer.library_service.dto;

public record TrackResponseDTO(Long id, String title, Integer duration, Object album) {}