package com.movie.exceptions;

public class TheaterDoesNotExists extends RuntimeException {
    private static final long serialVersionUID = 3141321;

    public TheaterDoesNotExists(){
        super("Theater does not exists.");
    }
}

