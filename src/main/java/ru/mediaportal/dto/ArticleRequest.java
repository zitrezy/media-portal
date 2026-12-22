package ru.mediaportal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record ArticleRequest(
        @NotBlank(message = "Заголовок не должен быть пустым")
        @Size(max = 200, message = "Заголовок не должен превышать 200 символов")
        String title,

        @NotBlank(message = "Текст статьи не должен быть пустым")
        @Size(max = 10000, message = "Текст статьи не должен превышать 10000 символов")
        String content,

        @NotBlank(message = "Автор не должен быть пустым")
        @Size(max = 150, message = "Имя автора не должно превышать 150 символов")
        String author,

        LocalDateTime publishedAt
) {
}
