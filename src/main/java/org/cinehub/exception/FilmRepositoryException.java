package org.cinehub.exception;

public class FilmRepositoryException extends RuntimeException {
    public FilmRepositoryException(String message, RuntimeException ex) {
        super(message);
    }
}
