package ru.mediaportal.repository;

import ru.mediaportal.entity.Episode;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EpisodeRepository extends JpaRepository<Episode, Long> {

    List<Episode> findAllByPodcastId(Long podcastId);

    boolean existsByPodcast_IdAndEpisodeNumber(
            Long podcastId,
            Integer episodeNumber
    );

    boolean existsByPodcast_IdAndEpisodeNumberAndIdNot(
            Long podcastId,
            Integer episodeNumber,
            Long episodeId
    );
}