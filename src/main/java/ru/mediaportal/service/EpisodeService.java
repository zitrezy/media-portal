package ru.mediaportal.service;

import ru.mediaportal.entity.Episode;
import ru.mediaportal.entity.Podcast;
import ru.mediaportal.exception.DuplicateEpisodeException;
import ru.mediaportal.exception.EpisodeNotFoundException;
import ru.mediaportal.exception.PodcastNotFoundException;
import ru.mediaportal.repository.EpisodeRepository;
import ru.mediaportal.repository.PodcastRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EpisodeService {

    private final EpisodeRepository episodeRepository;
    private final PodcastRepository podcastRepository;

    public EpisodeService(
            EpisodeRepository episodeRepository,
            PodcastRepository podcastRepository
    ) {
        this.episodeRepository = episodeRepository;
        this.podcastRepository = podcastRepository;
    }

    public Episode createEpisode(
            Long podcastId,
            Integer episodeNumber,
            String title,
            String audioUrl,
            Integer durationSeconds
    ) {
        Podcast podcast = podcastRepository.findById(podcastId)
                .orElseThrow(() -> new PodcastNotFoundException(podcastId));
        if (episodeRepository.existsByPodcast_IdAndEpisodeNumber(
                podcastId, episodeNumber)) {
            throw new DuplicateEpisodeException(episodeNumber);
        }
        Episode episode = new Episode(
                episodeNumber,
                title,
                audioUrl,
                durationSeconds,
                podcast
        );
        return episodeRepository.save(episode);
    }

    @Transactional(readOnly = true)
    public List<Episode> getEpisodesByPodcastId(Long podcastId) {
        if (!podcastRepository.existsById(podcastId)) {
            throw new PodcastNotFoundException(podcastId);
        }

        return episodeRepository.findAllByPodcastId(podcastId);
    }

    @Transactional(readOnly = true)
    public Episode getEpisodeById(Long id) {
        return episodeRepository.findById(id)
                .orElseThrow(() -> new EpisodeNotFoundException(id));
    }

    public Episode updateEpisode(
            Long id,
            Integer episodeNumber,
            String title,
            String audioUrl,
            Integer durationSeconds
    ) {
        Episode episode = getEpisodeById(id);
        if (episodeRepository.existsByPodcast_IdAndEpisodeNumberAndIdNot(
                episode.getPodcast().getId(), episodeNumber, id)) {
            throw new DuplicateEpisodeException(episodeNumber);
        }
        episode.setEpisodeNumber(episodeNumber);
        episode.setTitle(title);
        episode.setAudioUrl(audioUrl);
        episode.setDurationSeconds(durationSeconds);
        return episodeRepository.save(episode);
    }

    public void deleteEpisode(Long id) {
        Episode episode = getEpisodeById(id);
        episodeRepository.delete(episode);
    }
}
