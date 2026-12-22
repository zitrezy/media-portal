package ru.mediaportal.service;

import ru.mediaportal.entity.Video;
import ru.mediaportal.exception.VideoNotFoundException;
import ru.mediaportal.repository.VideoRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VideoServiceTest {

    @Mock
    private VideoRepository videoRepository;

    @InjectMocks
    private VideoService videoService;

    @Test
    void createVideo_shouldSaveVideo() {
        Video video = new Video(
                "Тестовое видео",
                "https://example.com/video.mp4",
                300
        );

        when(videoRepository.save(any(Video.class))).thenReturn(video);

        Video result = videoService.createVideo(
                "Тестовое видео",
                "https://example.com/video.mp4",
                300
        );

        assertEquals("Тестовое видео", result.getTitle());
        assertEquals("https://example.com/video.mp4", result.getUrl());
        assertEquals(300, result.getDurationSeconds());

        verify(videoRepository).save(any(Video.class));
    }

    @Test
    void getAllVideos_shouldReturnAllVideos() {
        List<Video> videos = List.of(
                new Video("Видео 1", "https://example.com/1.mp4", 300),
                new Video("Видео 2", "https://example.com/2.mp4", 600)
        );

        when(videoRepository.findAll()).thenReturn(videos);

        List<Video> result = videoService.getAllVideos();

        assertEquals(2, result.size());
        assertEquals("Видео 1", result.get(0).getTitle());
        assertEquals("Видео 2", result.get(1).getTitle());

        verify(videoRepository).findAll();
    }

    @Test
    void getVideoById_shouldReturnVideo() {
        Long videoId = 1L;

        Video video = new Video(
                "Тестовое видео",
                "https://example.com/video.mp4",
                300
        );

        when(videoRepository.findById(videoId))
                .thenReturn(java.util.Optional.of(video));

        Video result = videoService.getVideoById(videoId);

        assertEquals("Тестовое видео", result.getTitle());
        assertEquals(300, result.getDurationSeconds());

        verify(videoRepository).findById(videoId);
    }

    @Test
    void getVideoById_shouldThrowExceptionWhenVideoNotFound() {
        Long videoId = 999L;

        when(videoRepository.findById(videoId))
                .thenReturn(java.util.Optional.empty());

        VideoNotFoundException exception = assertThrows(
                VideoNotFoundException.class,
                () -> videoService.getVideoById(videoId)
        );

        assertEquals("Видео с ID 999 не найдено", exception.getMessage());

        verify(videoRepository).findById(videoId);
    }

    @Test
    void updateVideo_shouldUpdateVideo() {
        Long videoId = 1L;

        Video video = new Video(
                "Старое видео",
                "https://example.com/old.mp4",
                300
        );

        when(videoRepository.findById(videoId))
                .thenReturn(java.util.Optional.of(video));

        when(videoRepository.save(any(Video.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Video result = videoService.updateVideo(
                videoId,
                "Новое видео",
                "https://example.com/new.mp4",
                600
        );

        assertEquals("Новое видео", result.getTitle());
        assertEquals("https://example.com/new.mp4", result.getUrl());
        assertEquals(600, result.getDurationSeconds());

        verify(videoRepository).findById(videoId);
        verify(videoRepository).save(video);
    }

    @Test
    void deleteVideo_shouldDeleteVideo() {
        Long videoId = 1L;

        Video video = new Video(
                "Тестовое видео",
                "https://example.com/video.mp4",
                300
        );

        when(videoRepository.findById(videoId))
                .thenReturn(java.util.Optional.of(video));

        videoService.deleteVideo(videoId);

        verify(videoRepository).findById(videoId);
        verify(videoRepository).delete(video);
    }
}