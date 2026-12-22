package ru.mediaportal.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.mediaportal.entity.Article;
import ru.mediaportal.service.ArticleService;
import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ArticleController.class)
class ArticleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ArticleService articleService;

    @Test
    void createArticle_shouldReturnCreatedArticle() throws Exception {
        Article article = createTestArticle();

        when(articleService.createArticle(
                eq("Java"),
                eq("Текст статьи"),
                eq("Иван"),
                any(LocalDateTime.class)
        )).thenReturn(article);

        mockMvc.perform(post("/api/articles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Java",
                                    "content": "Текст статьи",
                                    "author": "Иван",
                                    "publishedAt": "2026-12-22T10:00:00"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Java"))
                .andExpect(jsonPath("$.content").value("Текст статьи"))
                .andExpect(jsonPath("$.author").value("Иван"));
    }

    @Test
    void getAllArticles_shouldReturnArticleList() throws Exception {
        Article article = createTestArticle();

        when(articleService.getAllArticles()).thenReturn(List.of(article));

        mockMvc.perform(get("/api/articles"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("Java"))
                .andExpect(jsonPath("$[0].author").value("Иван"));
    }

    @Test
    void getArticleById_shouldReturnArticle() throws Exception {
        Article article = createTestArticle();

        when(articleService.getArticleById(1L)).thenReturn(article);

        mockMvc.perform(get("/api/articles/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Java"))
                .andExpect(jsonPath("$.content").value("Текст статьи"))
                .andExpect(jsonPath("$.author").value("Иван"));
    }

    private Article createTestArticle() {
        Article article = mock(Article.class);

        when(article.getId()).thenReturn(1L);
        when(article.getTitle()).thenReturn("Java");
        when(article.getContent()).thenReturn("Текст статьи");
        when(article.getAuthor()).thenReturn("Иван");
        when(article.getPublishedAt())
                .thenReturn(LocalDateTime.of(2026, 12, 22, 10, 0));

        return article;
    }

    @Test
    void updateArticle_shouldReturnUpdatedArticle() throws Exception {
        Article article = createTestArticle();

        when(articleService.updateArticle(
                eq(1L),
                eq("Новый заголовок"),
                eq("Новый текст"),
                eq("Пётр"),
                any(LocalDateTime.class)
        )).thenReturn(article);

        mockMvc.perform(put("/api/articles/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "title": "Новый заголовок",
                                "content": "Новый текст",
                                "author": "Пётр",
                                "publishedAt": "2026-12-22T10:00:00"
                            }
                            """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void deleteArticle_shouldReturnNoContent() throws Exception {
        mockMvc.perform(delete("/api/articles/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void createArticle_shouldReturnBadRequestWhenTitleIsBlank() throws Exception {
        mockMvc.perform(post("/api/articles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "title": "",
                                "content": "Текст статьи",
                                "author": "Иван",
                                "publishedAt": "2026-12-22T10:00:00"
                            }
                            """))
                .andExpect(status().isBadRequest());
    }
}