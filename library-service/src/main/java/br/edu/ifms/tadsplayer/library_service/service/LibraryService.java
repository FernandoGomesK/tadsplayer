// LibraryService.java
package br.edu.ifms.tadsplayer.library_service.service;

import br.edu.ifms.tadsplayer.library_service.dto.*;
import br.edu.ifms.tadsplayer.library_service.entity.*;
import br.edu.ifms.tadsplayer.library_service.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibraryService {

    private final PlaylistRepository playlistRepository;
    private final FavoriteRepository favoriteRepository;
    private final FollowedArtistRepository followedArtistRepository;
    private final RestClient catalogueClient;

    public LibraryService(PlaylistRepository playlistRepository,
                          FavoriteRepository favoriteRepository,
                          FollowedArtistRepository followedArtistRepository,
                          RestClient catalogueClient) {
        this.playlistRepository = playlistRepository;
        this.favoriteRepository = favoriteRepository;
        this.followedArtistRepository = followedArtistRepository;
        this.catalogueClient = catalogueClient;
    }

    private TrackResponseDTO buscarTrackNoCatalogo(Long trackId) {
        try {
            return catalogueClient.get()
                    .uri("/tracks/{id}", trackId)
                    .retrieve()
                    .body(TrackResponseDTO.class);
        } catch (RestClientResponseException e) {
            throw new IllegalArgumentException("Música não encontrada no catálogo: " + trackId);
        }
    }

    public Playlist criarPlaylist(CreatePlaylistDTO dto) {
        return playlistRepository.save(new Playlist(dto.name(), dto.userId(), dto.isPublic()));
    }

    public PlaylistDetailDTO adicionarMusica(Long playlistId, Long trackId) {
        Playlist playlist = playlistRepository.findById(playlistId)
                .orElseThrow(() -> new IllegalArgumentException("Playlist não encontrada: " + playlistId));

        buscarTrackNoCatalogo(trackId); // Validação síncrona via RestClient

        if (!playlist.getTrackIds().contains(trackId)) {
            playlist.getTrackIds().add(trackId);
            playlistRepository.save(playlist);
        }

        return detalharPlaylist(playlistId);
    }

    public PlaylistDetailDTO removerMusica(Long playlistId, Long trackId) {
        Playlist playlist = playlistRepository.findById(playlistId)
                .orElseThrow(() -> new IllegalArgumentException("Playlist não encontrada: " + playlistId));

        playlist.getTrackIds().remove(trackId);
        playlistRepository.save(playlist);

        return detalharPlaylist(playlistId);
    }

    public PlaylistDetailDTO detalharPlaylist(Long playlistId) {
        Playlist playlist = playlistRepository.findById(playlistId)
                .orElseThrow(() -> new IllegalArgumentException("Playlist não encontrada: " + playlistId));

        List<TrackResponseDTO> tracksCompletas = new ArrayList<>();
        for (Long id : playlist.getTrackIds()) {
            try {
                tracksCompletas.add(buscarTrackNoCatalogo(id));
            } catch (IllegalArgumentException ignored) {
            }
        }

        return new PlaylistDetailDTO(
                playlist.getId(),
                playlist.getName(),
                playlist.getUserId(),
                playlist.getIsPublic(),
                tracksCompletas
        );
    }

    public Favorite curtirMusica(TrackIdRequestDTO dto) {
        buscarTrackNoCatalogo(dto.trackId());
        return favoriteRepository.save(new Favorite(dto.userId(), dto.trackId()));
    }

    public List<Favorite> listarFavoritos(Long userId) {
        return favoriteRepository.findByUserId(userId);
    }

    public FollowedArtist seguirArtista(FollowArtistDTO dto) {
        return followedArtistRepository.save(new FollowedArtist(dto.userId(), dto.artistId()));
    }

    public List<FollowedArtist> listarSeguindo(Long userId) {
        return followedArtistRepository.findByUserId(userId);
    }
}