package ru.mediaportal.service;

import ru.mediaportal.entity.Podcast;
import ru.mediaportal.exception.PodcastNotFoundException;
import ru.mediaportal.repository.PodcastRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PodcastServiceTest {

    @Mock
    private PodcastRepository podcastRepository;

    @InjectMocks
    private PodcastService podcastService;

    @Test
    void createPodcast_shouldSavePodcast() {
        Podcast podcast = new Podcast("Java подкаст");
        when(podcastRepository.save(any(Podcast.class)))
                .thenReturn(podcast);
        Podcast result = podcastService.createPodcast("Java подкаст");
        assertNotNull(result);
        assertEquals("Java подкаст", result.getTitle());
        verify(podcastRepository).save(any(Podcast.class));
    }

    @Test
    void getAllPodcasts_shouldReturnAllPodcasts() {
        List<Podcast> podcasts = List.of(
                new Podcast("Java"),
                new Podcast("Python")
        );
        when(podcastRepository.findAll()).thenReturn(podcasts);
        List<Podcast> result = podcastService.getAllPodcasts();
        assertEquals(2, result.size());
        assertEquals(podcasts, result);
        verify(podcastRepository).findAll();
    }

    @Test
    void getPodcastById_shouldReturnPodcast() {
        Podcast podcast = new Podcast("Java подкаст");
        when(podcastRepository.findById(1L))
                .thenReturn(Optional.of(podcast));
        Podcast result = podcastService.getPodcastById(1L);
        assertNotNull(result);
        assertEquals("Java подкаст", result.getTitle());
        verify(podcastRepository).findById(1L);
    }

    @Test
    void getPodcastById_shouldThrowExceptionWhenPodcastNotFound() {
        when(podcastRepository.findById(999L))
                .thenReturn(Optional.empty());
        assertThrows(
                PodcastNotFoundException.class,
                () -> podcastService.getPodcastById(999L)
        );
        verify(podcastRepository).findById(999L);
    }

    @Test
    void updatePodcast_shouldUpdatePodcast() {
        Podcast podcast = new Podcast("Старое название");
        when(podcastRepository.findById(1L))
                .thenReturn(Optional.of(podcast));
        when(podcastRepository.save(any(Podcast.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        Podcast result = podcastService.updatePodcast(1L, "Новое название");
        assertEquals("Новое название", result.getTitle());
        verify(podcastRepository).findById(1L);
        verify(podcastRepository).save(podcast);
    }

    @Test
    void deletePodcast_shouldDeletePodcast() {
        Podcast podcast = new Podcast("Java подкаст");

        when(podcastRepository.findById(1L))
                .thenReturn(Optional.of(podcast));
        podcastService.deletePodcast(1L);
        verify(podcastRepository).findById(1L);
        verify(podcastRepository).delete(podcast);
    }
}
