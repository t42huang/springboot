package com.movie.services;

import com.movie.Entities.Movie;
import com.movie.convertor.MovieConvertor;
import com.movie.exceptions.MovieAlreadyExist;
import com.movie.repositories.MovieRepository;
import com.movie.request.MovieRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    public String addMovie(MovieRequest movieRequest){
        Movie movieByName = movieRepository.findByMovieName(movieRequest.getMovieName());
        if (movieByName != null && movieByName.getLanguage().equals(movieRequest.getLanguage())){
            throw new MovieAlreadyExist();
        }


        Movie movie = MovieConvertor.movieDtoToMovie(movieRequest);
        movieRepository.save(movie);
        return "this movie has been added successfully.";

    }
}
