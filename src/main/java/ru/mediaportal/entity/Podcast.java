package ru.mediaportal.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "podcasts")
public class Podcast {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @OneToMany(
            mappedBy = "podcast",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Episode> episodes = new ArrayList<>();

    protected Podcast() {}

    public Podcast(String title) {
        this.title = title;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public List<Episode> getEpisodes() {
        return episodes;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}