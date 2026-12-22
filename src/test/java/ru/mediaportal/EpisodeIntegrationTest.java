package ru.mediaportal;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class EpisodeIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createEpisodeAndGetById_shouldReturnSavedEpisode() throws Exception {
        String podcastResponse = mockMvc.perform(post("/api/podcasts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "title": "Интеграционный подкаст"
                            }
                            """))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        JsonNode podcastJson = objectMapper.readTree(podcastResponse);
        long podcastId = podcastJson.get("id").asLong();

        String episodeResponse = mockMvc.perform(
                        post("/api/podcasts/" + podcastId + "/episodes")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                    {
                                        "episodeNumber": 1,
                                        "title": "Первый выпуск",
                                        "audioUrl": "https://example.com/audio.mp3",
                                        "durationSeconds": 600
                                    }
                                    """))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        long episodeId = objectMapper.readTree(episodeResponse)
                .get("id")
                .asLong();

        mockMvc.perform(get("/api/episodes/" + episodeId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(episodeId))
                .andExpect(jsonPath("$.episodeNumber").value(1))
                .andExpect(jsonPath("$.title").value("Первый выпуск"))
                .andExpect(jsonPath("$.podcastId").value(podcastId));
    }

    @Test
    void getEpisodesByPodcastId_shouldReturnEpisodesOfPodcast() throws Exception {
        String podcastResponse = mockMvc.perform(post("/api/podcasts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "title": "Подкаст для проверки списка"
                            }
                            """))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        long podcastId = objectMapper.readTree(podcastResponse)
                .get("id")
                .asLong();

        mockMvc.perform(post("/api/podcasts/" + podcastId + "/episodes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "episodeNumber": 1,
                                "title": "Эпизод для списка",
                                "audioUrl": "https://example.com/episode.mp3",
                                "durationSeconds": 500
                            }
                            """))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/api/podcasts/" + podcastId + "/episodes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Эпизод для списка"))
                .andExpect(jsonPath("$[0].podcastId").value(podcastId));
    }

}