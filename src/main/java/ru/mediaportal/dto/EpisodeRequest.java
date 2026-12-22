package ru.mediaportal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record EpisodeRequest(

        @NotNull(message = "Номер эпизода обязателен")
        @Positive(message = "Номер эпизода должен быть положительным")
        Integer episodeNumber,

        @NotBlank(message = "Название эпизода обязательно")
        @Size(max = 200)
        String title,

        @NotBlank(message = "URL аудиофайла обязателен")
        @Size(max = 1000)
        String audioUrl,

        @NotNull(message = "Длительность обязательна")
        @Positive(message = "Длительность должна быть положительной")
        Integer durationSeconds

) {}