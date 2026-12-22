package ru.mediaportal.service;

import ru.mediaportal.entity.Article;
import ru.mediaportal.exception.ArticleNotFoundException;
import ru.mediaportal.repository.ArticleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ArticleServiceTest {

    @Mock
    private ArticleRepository articleRepository;

    @InjectMocks
    private ArticleService articleService;

    @Test
    void createArticle_shouldSaveArticle() {
        LocalDateTime publishedAt = LocalDateTime.of(2026, 12, 21, 12, 0);
        Article article = new Article(
                "Тестовая статья",
                "Текст статьи",
                "Автор",
                publishedAt
        );
        when(articleRepository.save(any(Article.class)))
                .thenReturn(article);
        Article result = articleService.createArticle(
                "Тестовая статья",
                "Текст статьи",
                "Автор",
                publishedAt
        );
        assertEquals("Тестовая статья", result.getTitle());
        assertEquals("Текст статьи", result.getContent());
        assertEquals("Автор", result.getAuthor());
        assertEquals(publishedAt, result.getPublishedAt());
        verify(articleRepository).save(any(Article.class));
    }

    @Test
    void createArticle_shouldSetCurrentDateWhenPublishedAtIsNull() {
        when(articleRepository.save(any(Article.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        Article result = articleService.createArticle(
                "Тестовая статья",
                "Текст статьи",
                "Автор",
                null
        );
        assertNotNull(result.getPublishedAt());
        assertTrue(
                result.getPublishedAt().isBefore(LocalDateTime.now().plusSeconds(1))
        );

        verify(articleRepository).save(any(Article.class));
    }

    @Test
    void getAllArticles_shouldReturnAllArticles() {
        List<Article> articles = List.of(
                new Article(
                        "Первая статья",
                        "Текст 1",
                        "Автор 1",
                        LocalDateTime.now()
                ),
                new Article(
                        "Вторая статья",
                        "Текст 2",
                        "Автор 2",
                        LocalDateTime.now()
                )
        );

        when(articleRepository.findAll()).thenReturn(articles);

        List<Article> result = articleService.getAllArticles();

        assertEquals(2, result.size());
        assertEquals("Первая статья", result.get(0).getTitle());
        assertEquals("Вторая статья", result.get(1).getTitle());

        verify(articleRepository).findAll();
    }

    @Test
    void getArticleById_shouldReturnArticle() {
        Long articleId = 1L;

        Article article = new Article(
                "Тестовая статья",
                "Текст статьи",
                "Автор",
                LocalDateTime.now()
        );

        when(articleRepository.findById(articleId))
                .thenReturn(java.util.Optional.of(article));

        Article result = articleService.getArticleById(articleId);

        assertEquals("Тестовая статья", result.getTitle());
        assertEquals("Текст статьи", result.getContent());

        verify(articleRepository).findById(articleId);
    }

    @Test
    void getArticleById_shouldThrowExceptionWhenArticleNotFound() {
        Long articleId = 999L;

        when(articleRepository.findById(articleId))
                .thenReturn(java.util.Optional.empty());

        ArticleNotFoundException exception = assertThrows(
                ArticleNotFoundException.class,
                () -> articleService.getArticleById(articleId)
        );

        assertEquals("Статья с ID 999 не найдена", exception.getMessage());

        verify(articleRepository).findById(articleId);
    }

    @Test
    void updateArticle_shouldUpdateArticle() {
        Long articleId = 1L;

        Article article = new Article(
                "Старый заголовок",
                "Старый текст",
                "Старый автор",
                LocalDateTime.of(2026, 12, 20, 10, 0)
        );

        LocalDateTime newPublishedAt =
                LocalDateTime.of(2026, 12, 21, 12, 0);

        when(articleRepository.findById(articleId))
                .thenReturn(java.util.Optional.of(article));

        when(articleRepository.save(any(Article.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Article result = articleService.updateArticle(
                articleId,
                "Новый заголовок",
                "Новый текст",
                "Новый автор",
                newPublishedAt
        );
        assertEquals("Новый заголовок", result.getTitle());
        assertEquals("Новый текст", result.getContent());
        assertEquals("Новый автор", result.getAuthor());
        assertEquals(newPublishedAt, result.getPublishedAt());
        verify(articleRepository).findById(articleId);
        verify(articleRepository).save(article);
    }

    @Test
    void deleteArticle_shouldDeleteArticle() {
        Long articleId = 1L;

        Article article = new Article(
                "Тестовая статья",
                "Текст статьи",
                "Автор",
                LocalDateTime.now()
        );
        when(articleRepository.findById(articleId))
                .thenReturn(java.util.Optional.of(article));
        articleService.deleteArticle(articleId);
        verify(articleRepository).findById(articleId);
        verify(articleRepository).delete(article);
    }
}