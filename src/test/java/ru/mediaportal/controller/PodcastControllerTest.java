package ru.mediaportal.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.mediaportal.entity.Podcast;
import ru.mediaportal.service.PodcastService;

import java.util.List;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PodcastController.class)
class PodcastControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PodcastService podcastService;

    @Test
    void createPodcast_shouldReturnCreatedPodcast() throws Exception {
        Podcast podcast = createTestPodcast();

        when(podcastService.createPodcast("Java подкаст"))
                .thenReturn(podcast);

        mockMvc.perform(post("/api/podcasts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Java подкаст"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Java подкаст"));
    }

    @Test
    void getAllPodcasts_shouldReturnPodcastList() throws Exception {
        Podcast podcast = createTestPodcast();

        when(podcastService.getAllPodcasts())
                .thenReturn(List.of(podcast));

        mockMvc.perform(get("/api/podcasts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("Java подкаст"));
    }

    @Test
    void getPodcastById_shouldReturnPodcast() throws Exception {
        Podcast podcast = createTestPodcast();

        when(podcastService.getPodcastById(1L))
                .thenReturn(podcast);

        mockMvc.perform(get("/api/podcasts/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Java подкаст"));
    }

    @Test
    void updatePodcast_shouldReturnUpdatedPodcast() throws Exception {
        Podcast podcast = createTestPodcast();

        when(podcastService.updatePodcast(1L, "Новый подкаст"))
                .thenReturn(podcast);

        mockMvc.perform(put("/api/podcasts/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "title": "Новый подкаст"
                            }
                            """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void deletePodcast_shouldReturnNoContent() throws Exception {
        mockMvc.perform(delete("/api/podcasts/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void createPodcast_shouldReturnBadRequestWhenTitleIsBlank() throws Exception {
        mockMvc.perform(post("/api/podcasts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "title": ""
                            }
                            """))
                .andExpect(status().isBadRequest());
    }

    private Podcast createTestPodcast() {
        Podcast podcast = mock(Podcast.class);

        when(podcast.getId()).thenReturn(1L);
        when(podcast.getTitle()).thenReturn("Java подкаст");

        return podcast;
    }
}