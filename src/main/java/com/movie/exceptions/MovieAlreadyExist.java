package com.movie.exceptions;

public class MovieAlreadyExist extends RuntimeException{
    private static final long serialVersionUID = 3141321;

    public MovieAlreadyExist(){
        super("Movie is already exist with same name and language.");
    }
}
