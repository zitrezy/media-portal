package ru.mediaportal.service;

import ru.mediaportal.entity.Episode;
import ru.mediaportal.entity.Podcast;
import ru.mediaportal.exception.DuplicateEpisodeException;
import ru.mediaportal.exception.EpisodeNotFoundException;
import ru.mediaportal.exception.PodcastNotFoundException;
import ru.mediaportal.repository.EpisodeRepository;
import ru.mediaportal.repository.PodcastRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EpisodeServiceTest {

    @Mock
    private EpisodeRepository episodeRepository;

    @Mock
    private PodcastRepository podcastRepository;

    @InjectMocks
    private EpisodeService episodeService;

    private void setPodcastId(Podcast podcast, Long id) {
        try {
            Field field = Podcast.class.getDeclaredField("id");
            field.setAccessible(true);
            field.set(podcast, id);
        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    @Test
    void createEpisode_shouldSaveEpisode() {
        Podcast podcast = new Podcast("Java подкаст");

        when(podcastRepository.findById(1L))
                .thenReturn(Optional.of(podcast));

        when(episodeRepository.existsByPodcast_IdAndEpisodeNumber(1L, 1))
                .thenReturn(false);

        when(episodeRepository.save(any(Episode.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Episode result = episodeService.createEpisode(
                1L, 1, "Первый выпуск", "https://example.com/audio.mp3", 600
        );

        assertNotNull(result);
        assertEquals(1, result.getEpisodeNumber());
        assertEquals("Первый выпуск", result.getTitle());
        assertEquals("https://example.com/audio.mp3", result.getAudioUrl());
        assertEquals(600, result.getDurationSeconds());

        verify(podcastRepository).findById(1L);
        verify(episodeRepository).save(any(Episode.class));
    }

    @Test
    void getEpisodesByPodcastId_shouldReturnEpisodes() {
        Podcast podcast = new Podcast("Java подкаст");

        List<Episode> episodes = List.of(
                new Episode(1, "Первый выпуск", "audio1.mp3", 600, podcast),
                new Episode(2, "Второй выпуск", "audio2.mp3", 700, podcast)
        );

        when(podcastRepository.existsById(1L)).thenReturn(true);
        when(episodeRepository.findAllByPodcastId(1L)).thenReturn(episodes);

        List<Episode> result = episodeService.getEpisodesByPodcastId(1L);

        assertEquals(2, result.size());
        assertEquals(episodes, result);

        verify(podcastRepository).existsById(1L);
        verify(episodeRepository).findAllByPodcastId(1L);
    }

    @Test
    void getEpisodeById_shouldReturnEpisode() {
        Podcast podcast = new Podcast("Java подкаст");
        Episode episode = new Episode(
                1, "Первый выпуск", "audio.mp3", 600, podcast
        );

        when(episodeRepository.findById(1L))
                .thenReturn(Optional.of(episode));

        Episode result = episodeService.getEpisodeById(1L);

        assertNotNull(result);
        assertEquals("Первый выпуск", result.getTitle());

        verify(episodeRepository).findById(1L);
    }

    @Test
    void createEpisode_shouldThrowExceptionWhenPodcastNotFound() {
        when(podcastRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                PodcastNotFoundException.class,
                () -> episodeService.createEpisode(
                        999L, 1, "Первый выпуск", "audio.mp3", 600
                )
        );

        verify(podcastRepository).findById(999L);
        verify(episodeRepository, never()).save(any(Episode.class));
    }

    @Test
    void getEpisodesByPodcastId_shouldThrowExceptionWhenPodcastNotFound() {
        when(podcastRepository.existsById(999L)).thenReturn(false);

        assertThrows(
                PodcastNotFoundException.class,
                () -> episodeService.getEpisodesByPodcastId(999L)
        );

        verify(podcastRepository).existsById(999L);
        verify(episodeRepository, never()).findAllByPodcastId(anyLong());
    }

    @Test
    void getEpisodeById_shouldThrowExceptionWhenEpisodeNotFound() {
        when(episodeRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                EpisodeNotFoundException.class,
                () -> episodeService.getEpisodeById(999L)
        );

        verify(episodeRepository).findById(999L);
    }

    @Test
    void updateEpisode_shouldUpdateEpisode() {
        Podcast podcast = new Podcast("Java подкаст");
        setPodcastId(podcast, 1L);
        Episode episode = new Episode(
                1, "Старое название", "old.mp3", 600, podcast
        );


        when(episodeRepository.findById(1L))
                .thenReturn(Optional.of(episode));

        when(episodeRepository
                .existsByPodcast_IdAndEpisodeNumberAndIdNot(1L, 2, 1L))
                .thenReturn(false);

        when(episodeRepository.save(any(Episode.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Episode result = episodeService.updateEpisode(
                1L, 2, "Новое название", "new.mp3", 900
        );

        assertEquals(2, result.getEpisodeNumber());
        assertEquals("Новое название", result.getTitle());
        assertEquals("new.mp3", result.getAudioUrl());
        assertEquals(900, result.getDurationSeconds());

        verify(episodeRepository).save(episode);
    }

    @Test
    void deleteEpisode_shouldDeleteEpisode() {
        Podcast podcast = new Podcast("Java подкаст");
        Episode episode = new Episode(
                1, "Первый выпуск", "audio.mp3", 600, podcast
        );

        when(episodeRepository.findById(1L))
                .thenReturn(Optional.of(episode));

        episodeService.deleteEpisode(1L);

        verify(episodeRepository).findById(1L);
        verify(episodeRepository).delete(episode);
    }

    @Test
    void createEpisode_shouldThrowExceptionWhenEpisodeNumberAlreadyExists() {
        Podcast podcast = new Podcast("Java подкаст");

        when(podcastRepository.findById(1L))
                .thenReturn(Optional.of(podcast));

        when(episodeRepository.existsByPodcast_IdAndEpisodeNumber(1L, 1))
                .thenReturn(true);

        assertThrows(
                DuplicateEpisodeException.class,
                () -> episodeService.createEpisode(
                        1L, 1, "Новый выпуск", "audio.mp3", 600
                )
        );

        verify(episodeRepository, never()).save(any(Episode.class));
    }

    @Test
    void updateEpisode_shouldThrowExceptionWhenEpisodeNumberAlreadyExists() {
        Podcast podcast = new Podcast("Java подкаст");
        setPodcastId(podcast, 1L);
        Episode episode = new Episode(
                1, "Первый выпуск", "audio1.mp3", 600, podcast
        );

        when(episodeRepository.findById(1L))
                .thenReturn(Optional.of(episode));

        when(episodeRepository
                .existsByPodcast_IdAndEpisodeNumberAndIdNot(1L, 2, 1L))
                .thenReturn(true);

        assertThrows(
                DuplicateEpisodeException.class,
                () -> episodeService.updateEpisode(
                        1L, 2, "Новое название", "audio2.mp3", 700
                )
        );

        verify(episodeRepository, never()).save(any(Episode.class));
    }
}
