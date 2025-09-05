package com.movie.exceptions;

public class TheaterIsExists extends RuntimeException {
    private static final long serialVersionUID = 3141321;

    public TheaterIsExists() {
        super("Theater does not exists.");
    }
}
