package com.movie.request;

import lombok.Data;

@Data
public class TheaterSeatRequest {
    private String address;
    private Integer noOfSeatInRow;
    private Integer getNoOfPremiumSeat;
    private Integer noOfClassicSeat;
}
