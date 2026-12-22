package ru.mediaportal.dto;

public class VideoResponse {

    private Long id;
    private String title;
    private String url;
    private Integer durationSeconds;

    public VideoResponse(
            Long id,
            String title,
            String url,
            Integer durationSeconds
    ) {
        this.id = id;
        this.title = title;
        this.url = url;
        this.durationSeconds = durationSeconds;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getUrl() {
        return url;
    }

    public Integer getDurationSeconds() {
        return durationSeconds;
    }
}
