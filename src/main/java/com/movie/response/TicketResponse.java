package com.movie.response;

import lombok.Builder;
import lombok.Data;

import java.sql.Time;
import java.util.Date;


@Data
@Builder
public class TicketResponse {

    private String bookSeats;
    private String address;
    private String theaterName;
    private String movieName;
    private Date bookAt;
    private Time time;

    private Integer totalPrice;

}
