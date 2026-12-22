package ru.mediaportal.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ru.mediaportal.dto.EpisodeRequest;
import ru.mediaportal.dto.EpisodeResponse;
import ru.mediaportal.entity.Episode;
import ru.mediaportal.service.EpisodeService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EpisodeController {

    private final EpisodeService episodeService;

    public EpisodeController(EpisodeService episodeService) {
        this.episodeService = episodeService;
    }

    @PostMapping("/podcasts/{podcastId}/episodes")
    public ResponseEntity<EpisodeResponse> createEpisode(
            @PathVariable Long podcastId,
            @Valid @RequestBody EpisodeRequest request
    ) {
        Episode episode = episodeService.createEpisode(
                podcastId,
                request.episodeNumber(),
                request.title(),
                request.audioUrl(),
                request.durationSeconds()
        );
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(toResponse(episode));
    }

    @GetMapping("/podcasts/{podcastId}/episodes")
    public ResponseEntity<List<EpisodeResponse>> getEpisodesByPodcastId(
            @PathVariable Long podcastId
    ) {
        List<EpisodeResponse> episodes =
                episodeService.getEpisodesByPodcastId(podcastId)
                        .stream()
                        .map(this::toResponse)
                        .toList();
        return ResponseEntity.ok(episodes);
    }

    @GetMapping("/episodes/{id}")
    public ResponseEntity<EpisodeResponse> getEpisodeById(
            @PathVariable Long id
    ) {
        Episode episode = episodeService.getEpisodeById(id);
        return ResponseEntity.ok(toResponse(episode));
    }

    @PutMapping("/episodes/{id}")
    public ResponseEntity<EpisodeResponse> updateEpisode(
            @PathVariable Long id,
            @Valid @RequestBody EpisodeRequest request
    ) {
        Episode episode = episodeService.updateEpisode(
                id,
                request.episodeNumber(),
                request.title(),
                request.audioUrl(),
                request.durationSeconds()
        );
        return ResponseEntity.ok(toResponse(episode));
    }

    @DeleteMapping("/episodes/{id}")
    public ResponseEntity<Void> deleteEpisode(@PathVariable Long id) {
        episodeService.deleteEpisode(id);
        return ResponseEntity.noContent().build();
    }

    private EpisodeResponse toResponse(Episode episode) {
        return new EpisodeResponse(
                episode.getId(),
                episode.getEpisodeNumber(),
                episode.getTitle(),
                episode.getAudioUrl(),
                episode.getDurationSeconds(),
                episode.getPodcast().getId()
        );
    }
}
