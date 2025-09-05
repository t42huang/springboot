package com.movie.exceptions;

public class MovieDoesNotExists extends Throwable {
    public MovieDoesNotExists(){
        super("Movie is does not exist.");
    }
}
