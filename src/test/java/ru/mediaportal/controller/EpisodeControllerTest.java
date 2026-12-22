package ru.mediaportal.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import ru.mediaportal.entity.Episode;
import ru.mediaportal.entity.Podcast;
import ru.mediaportal.service.EpisodeService;

import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EpisodeController.class)
class EpisodeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EpisodeService episodeService;

    @Test
    void createEpisode_shouldReturnCreatedEpisode() throws Exception {
        Episode episode = createTestEpisode();

        when(episodeService.createEpisode(
                1L, 1, "Введение в Java", "https://example.com/audio.mp3", 600
        )).thenReturn(episode);

        mockMvc.perform(post("/api/podcasts/1/episodes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "episodeNumber": 1,
                                "title": "Введение в Java",
                                "audioUrl": "https://example.com/audio.mp3",
                                "durationSeconds": 600
                            }
                            """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Введение в Java"))
                .andExpect(jsonPath("$.podcastId").value(1));
    }

    @Test
    void getEpisodesByPodcastId_shouldReturnEpisodeList() throws Exception {
        Episode episode = createTestEpisode();

        when(episodeService.getEpisodesByPodcastId(1L))
                .thenReturn(List.of(episode));

        mockMvc.perform(get("/api/podcasts/1/episodes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("Введение в Java"))
                .andExpect(jsonPath("$[0].podcastId").value(1));
    }

    @Test
    void getEpisodeById_shouldReturnEpisode() throws Exception {
        Episode episode = createTestEpisode();

        when(episodeService.getEpisodeById(1L))
                .thenReturn(episode);

        mockMvc.perform(get("/api/episodes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.episodeNumber").value(1))
                .andExpect(jsonPath("$.title").value("Введение в Java"))
                .andExpect(jsonPath("$.podcastId").value(1));
    }

    private Episode createTestEpisode() {
        Podcast podcast = mock(Podcast.class);
        when(podcast.getId()).thenReturn(1L);

        Episode episode = mock(Episode.class);
        when(episode.getId()).thenReturn(1L);
        when(episode.getEpisodeNumber()).thenReturn(1);
        when(episode.getTitle()).thenReturn("Введение в Java");
        when(episode.getAudioUrl()).thenReturn("https://example.com/audio.mp3");
        when(episode.getDurationSeconds()).thenReturn(600);
        when(episode.getPodcast()).thenReturn(podcast);

        return episode;
    }

    @Test
    void updateEpisode_shouldReturnUpdatedEpisode() throws Exception {
        Episode episode = createTestEpisode();

        when(episodeService.updateEpisode(
                1L, 2, "Новый выпуск", "https://example.com/new.mp3", 900
        )).thenReturn(episode);

        mockMvc.perform(put("/api/episodes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "episodeNumber": 2,
                                "title": "Новый выпуск",
                                "audioUrl": "https://example.com/new.mp3",
                                "durationSeconds": 900
                            }
                            """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void deleteEpisode_shouldReturnNoContent() throws Exception {
        mockMvc.perform(delete("/api/episodes/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void createEpisode_shouldReturnBadRequestWhenTitleIsBlank() throws Exception {
        mockMvc.perform(post("/api/podcasts/1/episodes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "episodeNumber": 1,
                                "title": "",
                                "audioUrl": "https://example.com/audio.mp3",
                                "durationSeconds": 600
                            }
                            """))
                .andExpect(status().isBadRequest());
    }
}
