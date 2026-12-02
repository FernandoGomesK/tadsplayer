// PlaylistDetailDTO.java
package br.edu.ifms.tadsplayer.library_service.dto;

import java.util.List;

public record PlaylistDetailDTO(Long id, String name, Long userId, Boolean isPublic, List<TrackResponseDTO> tracks) {}