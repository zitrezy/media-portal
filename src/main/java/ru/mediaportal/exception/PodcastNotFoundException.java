package ru.mediaportal.exception;

public class PodcastNotFoundException extends RuntimeException {

    public PodcastNotFoundException(Long id) {
        super("Подкаст с ID " + id + " не найден");
    }
}