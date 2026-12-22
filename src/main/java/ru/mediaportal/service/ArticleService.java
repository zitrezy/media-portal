package ru.mediaportal.service;

import ru.mediaportal.entity.Article;
import ru.mediaportal.repository.ArticleRepository;
import ru.mediaportal.exception.ArticleNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public Article createArticle(
            String title,
            String content,
            String author,
            LocalDateTime publishedAt
    ) {
        Article article = new Article(
                title,
                content,
                author,
                publishedAt != null ? publishedAt : LocalDateTime.now()
        );
        return articleRepository.save(article);
    }

    @Transactional(readOnly = true)
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Article getArticleById(Long id) {
        return articleRepository.findById(id)
                .orElseThrow(() ->
                        new ArticleNotFoundException(
                                "Статья с ID " + id + " не найдена"
                        )
                );
    }

    public Article updateArticle(
            Long id,
            String title,
            String content,
            String author,
            LocalDateTime publishedAt
    ) {
        Article article = getArticleById(id);
        article.setTitle(title);
        article.setContent(content);
        article.setAuthor(author);
        article.setPublishedAt(
                publishedAt != null ? publishedAt : article.getPublishedAt()
        );
        return articleRepository.save(article);
    }

    public void deleteArticle(Long id) {
        Article article = getArticleById(id);
        articleRepository.delete(article);
    }
}
