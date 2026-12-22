package ru.mediaportal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PodcastRequest(

        @NotBlank(message = "Название подкаста обязательно")
        @Size(max = 200, message = "Название не должно превышать 200 символов")
        String title

) {}