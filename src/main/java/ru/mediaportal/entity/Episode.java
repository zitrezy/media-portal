package ru.mediaportal.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "episodes")
public class Episode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer episodeNumber;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, length = 1000)
    private String audioUrl;

    @Column(nullable = false)
    private Integer durationSeconds;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "podcast_id", nullable = false)
    private Podcast podcast;

    protected Episode() {}

    public Episode(Integer episodeNumber, String title,
                   String audioUrl, Integer durationSeconds,
                   Podcast podcast) {
        this.episodeNumber = episodeNumber;
        this.title = title;
        this.audioUrl = audioUrl;
        this.durationSeconds = durationSeconds;
        this.podcast = podcast;
    }

    public Long getId() { return id; }
    public Integer getEpisodeNumber() { return episodeNumber; }
    public String getTitle() { return title; }
    public String getAudioUrl() { return audioUrl; }
    public Integer getDurationSeconds() { return durationSeconds; }
    public Podcast getPodcast() { return podcast; }

    public void setEpisodeNumber(Integer episodeNumber) {
        this.episodeNumber = episodeNumber;
    }

    public void setTitle(String title) { this.title = title; }
    public void setAudioUrl(String audioUrl) { this.audioUrl = audioUrl; }
    public void setDurationSeconds(Integer durationSeconds) {
        this.durationSeconds = durationSeconds;
    }

    public void setPodcast(Podcast podcast) {
        this.podcast = podcast;
    }
}