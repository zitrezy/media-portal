
package ru.mediaportal.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ru.mediaportal.dto.PodcastRequest;
import ru.mediaportal.dto.PodcastResponse;
import ru.mediaportal.entity.Podcast;
import ru.mediaportal.service.PodcastService;

import java.util.List;

@RestController
@RequestMapping("/api/podcasts")
public class PodcastController {

    private final PodcastService podcastService;

    public PodcastController(PodcastService podcastService) {
        this.podcastService = podcastService;
    }

    @PostMapping
    public ResponseEntity<PodcastResponse> createPodcast(
            @Valid @RequestBody PodcastRequest request
    ) {
        Podcast podcast = podcastService.createPodcast(request.title());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(toResponse(podcast));
    }

    @GetMapping
    public ResponseEntity<List<PodcastResponse>> getAllPodcasts() {
        List<PodcastResponse> podcasts = podcastService.getAllPodcasts()
                .stream()
                .map(this::toResponse)
                .toList();
        return ResponseEntity.ok(podcasts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PodcastResponse> getPodcastById(
            @PathVariable Long id
    ) {
        Podcast podcast = podcastService.getPodcastById(id);
        return ResponseEntity.ok(toResponse(podcast));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PodcastResponse> updatePodcast(
            @PathVariable Long id,
            @Valid @RequestBody PodcastRequest request
    ) {
        Podcast podcast = podcastService.updatePodcast(id, request.title());
        return ResponseEntity.ok(toResponse(podcast));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePodcast(@PathVariable Long id) {
        podcastService.deletePodcast(id);
        return ResponseEntity.noContent().build();
    }

    private PodcastResponse toResponse(Podcast podcast) {
        return new PodcastResponse(
                podcast.getId(),
                podcast.getTitle()
        );
    }
}
