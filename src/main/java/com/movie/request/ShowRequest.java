package com.movie.request;

import com.movie.Entities.Movie;
import com.movie.Entities.ShowSeat;
import com.movie.Entities.Theater;
//import com.movie.Entities.Ticket;
import lombok.Data;

import java.sql.Time;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class ShowRequest {
    private Integer id;

    private Time time;

    private Date date;

    private Movie movie;

    private Theater theater;
    private List<ShowSeat> showSeatList = new ArrayList<>();

//    private List<Ticket> ticketList  = new ArrayList<>();


    private Time showStartTime;
    private Date showDate;
    private Integer theaterId;
    private Integer movieId;

}
