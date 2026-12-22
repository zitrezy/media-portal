package ru.mediaportal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class VideoRequest {

    @NotBlank
    @Size(max = 200)
    private String title;

    @NotBlank
    private String url;

    @NotNull
    @Positive
    private Integer durationSeconds;

    public String getTitle() {
        return title;
    }

    public String getUrl() {
        return url;
    }

    public Integer getDurationSeconds() {
        return durationSeconds;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setDurationSeconds(Integer durationSeconds) {
        this.durationSeconds = durationSeconds;
    }
}
