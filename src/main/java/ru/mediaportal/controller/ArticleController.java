package ru.mediaportal.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.mediaportal.dto.ArticleRequest;
import ru.mediaportal.dto.ArticleResponse;
import ru.mediaportal.entity.Article;
import ru.mediaportal.service.ArticleService;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @PostMapping
    public ResponseEntity<ArticleResponse> createArticle(
            @Valid @RequestBody ArticleRequest request
    ) {
        Article article = articleService.createArticle(
                request.title(),
                request.content(),
                request.author(),
                request.publishedAt()
        );
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(toResponse(article));
    }

    @GetMapping
    public ResponseEntity<List<ArticleResponse>> getAllArticles() {
        List<ArticleResponse> articles = articleService.getAllArticles()
                .stream()
                .map(this::toResponse)
                .toList();
        return ResponseEntity.ok(articles);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ArticleResponse> getArticleById(
            @PathVariable Long id
    ) {
        Article article = articleService.getArticleById(id);
        return ResponseEntity.ok(toResponse(article));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ArticleResponse> updateArticle(
            @PathVariable Long id,
            @Valid @RequestBody ArticleRequest request
    ) {
        Article article = articleService.updateArticle(
                id,
                request.title(),
                request.content(),
                request.author(),
                request.publishedAt()
        );
        return ResponseEntity.ok(toResponse(article));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArticle(
            @PathVariable Long id
    ) {
        articleService.deleteArticle(id);
        return ResponseEntity.noContent().build();
    }

    private ArticleResponse toResponse(Article article) {
        return new ArticleResponse(
                article.getId(),
                article.getTitle(),
                article.getContent(),
                article.getAuthor(),
                article.getPublishedAt()
        );
    }
}
