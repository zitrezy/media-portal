package ru.mediaportal.service;

import ru.mediaportal.entity.Podcast;
import ru.mediaportal.repository.PodcastRepository;
import ru.mediaportal.exception.PodcastNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PodcastService {

    private final PodcastRepository podcastRepository;

    public PodcastService(PodcastRepository podcastRepository) {
        this.podcastRepository = podcastRepository;
    }

    public Podcast createPodcast(String title) {
        Podcast podcast = new Podcast(title);
        return podcastRepository.save(podcast);
    }

    @Transactional(readOnly = true)
    public List<Podcast> getAllPodcasts() {
        return podcastRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Podcast getPodcastById(Long id) {
        return podcastRepository.findById(id)
                .orElseThrow(() ->
                        new PodcastNotFoundException(id));
    }

    public Podcast updatePodcast(Long id, String title) {
        Podcast podcast = getPodcastById(id);
        podcast.setTitle(title);
        return podcastRepository.save(podcast);
    }

    public void deletePodcast(Long id) {
        Podcast podcast = getPodcastById(id);
        podcastRepository.delete(podcast);
    }
}