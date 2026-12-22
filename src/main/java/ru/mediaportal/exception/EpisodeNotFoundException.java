package ru.mediaportal.exception;

public class EpisodeNotFoundException extends RuntimeException {

    public EpisodeNotFoundException(Long id) {
        super("Эпизод с ID " + id + " не найден");
    }
}