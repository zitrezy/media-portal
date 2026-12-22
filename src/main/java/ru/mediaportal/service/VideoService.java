package ru.mediaportal.service;

import ru.mediaportal.entity.Video;
import ru.mediaportal.repository.VideoRepository;
import ru.mediaportal.exception.VideoNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class VideoService {

    private final VideoRepository videoRepository;

    public VideoService(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    public Video createVideo(String title, String url, Integer durationSeconds) {
        Video video = new Video(title, url, durationSeconds);
        return videoRepository.save(video);
    }

    @Transactional(readOnly = true)
    public List<Video> getAllVideos() {
        return videoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Video getVideoById(Long id) {
        return videoRepository.findById(id)
                .orElseThrow(() ->
                        new VideoNotFoundException(
                                "Видео с ID " + id + " не найдено"
                        )
                );
    }

    public Video updateVideo(
            Long id,
            String title,
            String url,
            Integer durationSeconds
    ) {
        Video video = getVideoById(id);
        video.setTitle(title);
        video.setUrl(url);
        video.setDurationSeconds(durationSeconds);
        return videoRepository.save(video);
    }

    public void deleteVideo(Long id) {
        Video video = getVideoById(id);
        videoRepository.delete(video);
    }
}
