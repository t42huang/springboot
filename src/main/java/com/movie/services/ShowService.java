package com.movie.services;

import com.movie.Entities.*;
import com.movie.convertor.ShowConvertor;
import com.movie.enums.SeatType;
import com.movie.exceptions.MovieDoesNotExists;
import com.movie.exceptions.TheaterDoesNotExists;
import com.movie.repositories.MovieRepository;
import com.movie.repositories.ShowRepository;
import com.movie.repositories.TheaterRepository;
import com.movie.request.ShowRequest;
import com.movie.request.ShowSeatRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShowService {
    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private TheaterRepository theaterRepository;

    @Autowired
    private ShowRepository showRepository;

    public String addShow(ShowRequest showRequest) throws MovieDoesNotExists {

        Show show = ShowConvertor.showDtoToShow(showRequest);
        Optional<Movie> movieOpt = movieRepository.findById(showRequest.getMovieId() );
        if (movieOpt.isEmpty()){
            throw new MovieDoesNotExists();
        }

        Optional<Theater> theaterOpt = theaterRepository.findById(showRequest.getTheaterId());
        if (theaterOpt.isEmpty()){
            throw new TheaterDoesNotExists();
        }
        Theater theater = theaterOpt.get();
        Movie movie = movieOpt.get();

        show.setMovie(movie);
        show.setTheater(theater);
        show = showRepository.save(show);

        movie.getShows().add(show);
        theater.getShowList().add(show);

        movieRepository.save(movie);
        theaterRepository.save(theater);
        return "Show has been added successfully";
    }

    public String associateShowSeats(ShowSeatRequest showSeatRequest){
        Optional<Show> showOpt = showRepository.findById(showSeatRequest.getShowId());
        if (showOpt.isEmpty()){
            try {
                throw new MovieDoesNotExists();
            } catch (MovieDoesNotExists e) {
                e.printStackTrace();
            }
        }

        Show show = showOpt.get();
        Theater theater = show.getTheater();
        List<TheaterSeat> theaterSeatList = theater.getTheaterSeatList();
        List<ShowSeat> showSeatList = show.getShowSeatList();


        for (TheaterSeat theaterSeat : theaterSeatList){
            ShowSeat showSeat = new ShowSeat();
            showSeat.setSeatNo(theaterSeat.getSeatNo());
            showSeat.setSeatType(theaterSeat.getSeatType());
            if (showSeat.getSeatType().equals(SeatType.CLASSIC)){
                showSeat.setPrice(showSeatRequest.getPriceOfClassSeat());
            }else {
                showSeat.setPrice(showSeatRequest.getPriceOfPremiumSeat());
            }

            showSeat.setShow(show);
            showSeat.setAvailable(Boolean.TRUE);
            showSeat.setFoodContains(Boolean.FALSE);

            showSeatList.add(showSeat);
        }
        showRepository.save(show);
        return "Show Seats have been associated successfully";
    }
}
