package ru.mediaportal.exception;

public class DuplicateEpisodeException extends RuntimeException {

    public DuplicateEpisodeException(Integer episodeNumber) {
        super("Эпизод с номером " + episodeNumber + " уже существует в этом подкасте");
    }
}