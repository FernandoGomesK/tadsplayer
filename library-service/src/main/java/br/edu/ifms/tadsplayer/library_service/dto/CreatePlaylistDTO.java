// CreatePlaylistDTO.java
package br.edu.ifms.tadsplayer.library_service.dto;

public record CreatePlaylistDTO(String name, Long userId, Boolean isPublic) {}