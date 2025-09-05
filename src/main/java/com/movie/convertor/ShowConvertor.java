package com.movie.convertor;

import com.movie.Entities.Show;
import com.movie.request.ShowRequest;

public class ShowConvertor {
    public static Show showDtoToShow(ShowRequest showRequest){
        Show show = Show.builder()
                .time(showRequest.getTime())
                .date(showRequest.getDate())
                .showSeatList(showRequest.getShowSeatList())
                .movie(showRequest.getMovie())
                .theater(showRequest.getTheater())
//                .ticketList(showRequest.getTicketList())
                .build();
        return show;
    }
}
