package ru.mediaportal.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.mediaportal.entity.Video;
import ru.mediaportal.service.VideoService;

import java.util.List;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(VideoController.class)
class VideoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private VideoService videoService;

    @Test
    void createVideo_shouldReturnCreatedVideo() throws Exception {
        Video video = createTestVideo();

        when(videoService.createVideo(
                eq("Java"),
                eq("https://example.com/video"),
                eq(600)
        )).thenReturn(video);

        mockMvc.perform(post("/api/videos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Java",
                                    "url": "https://example.com/video",
                                    "durationSeconds": 600
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Java"))
                .andExpect(jsonPath("$.url").value("https://example.com/video"))
                .andExpect(jsonPath("$.durationSeconds").value(600));
    }

    @Test
    void getAllVideos_shouldReturnVideoList() throws Exception {
        Video video = createTestVideo();

        when(videoService.getAllVideos()).thenReturn(List.of(video));

        mockMvc.perform(get("/api/videos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("Java"))
                .andExpect(jsonPath("$[0].durationSeconds").value(600));
    }

    @Test
    void getVideoById_shouldReturnVideo() throws Exception {
        Video video = createTestVideo();

        when(videoService.getVideoById(1L)).thenReturn(video);

        mockMvc.perform(get("/api/videos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Java"))
                .andExpect(jsonPath("$.url").value("https://example.com/video"))
                .andExpect(jsonPath("$.durationSeconds").value(600));
    }

    @Test
    void updateVideo_shouldReturnUpdatedVideo() throws Exception {
        Video video = createTestVideo();

        when(videoService.updateVideo(
                eq(1L),
                eq("Новое видео"),
                eq("https://example.com/new-video"),
                eq(900)
        )).thenReturn(video);

        mockMvc.perform(put("/api/videos/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "title": "Новое видео",
                                "url": "https://example.com/new-video",
                                "durationSeconds": 900
                            }
                            """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void deleteVideo_shouldReturnNoContent() throws Exception {
        mockMvc.perform(delete("/api/videos/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void createVideo_shouldReturnBadRequestWhenTitleIsBlank() throws Exception {
        mockMvc.perform(post("/api/videos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "title": "",
                                "url": "https://example.com/video",
                                "durationSeconds": 600
                            }
                            """))
                .andExpect(status().isBadRequest());
    }

    private Video createTestVideo() {
        Video video = mock(Video.class);

        when(video.getId()).thenReturn(1L);
        when(video.getTitle()).thenReturn("Java");
        when(video.getUrl()).thenReturn("https://example.com/video");
        when(video.getDurationSeconds()).thenReturn(600);

        return video;
    }
}