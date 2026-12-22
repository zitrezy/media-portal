package ru.mediaportal.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.mediaportal.dto.VideoRequest;
import ru.mediaportal.dto.VideoResponse;
import ru.mediaportal.entity.Video;
import ru.mediaportal.service.VideoService;

import java.util.List;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @PostMapping
    public ResponseEntity<VideoResponse> createVideo(
            @Valid @RequestBody VideoRequest request
    ) {
        Video video = videoService.createVideo(
                request.getTitle(),
                request.getUrl(),
                request.getDurationSeconds()
        );
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(toResponse(video));
    }

    @GetMapping
    public ResponseEntity<List<VideoResponse>> getAllVideos() {
        List<VideoResponse> videos = videoService.getAllVideos()
                .stream()
                .map(this::toResponse)
                .toList();
        return ResponseEntity.ok(videos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VideoResponse> getVideoById(
            @PathVariable Long id
    ) {
        Video video = videoService.getVideoById(id);
        return ResponseEntity.ok(toResponse(video));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VideoResponse> updateVideo(
            @PathVariable Long id,
            @Valid @RequestBody VideoRequest request
    ) {
        Video video = videoService.updateVideo(
                id,
                request.getTitle(),
                request.getUrl(),
                request.getDurationSeconds()
        );
        return ResponseEntity.ok(toResponse(video));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVideo(@PathVariable Long id) {
        videoService.deleteVideo(id);
        return ResponseEntity.noContent().build();
    }

    private VideoResponse toResponse(Video video) {
        return new VideoResponse(
                video.getId(),
                video.getTitle(),
                video.getUrl(),
                video.getDurationSeconds()
        );
    }
}
