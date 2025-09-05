package com.movie.convertor;

import com.movie.Entities.Theater;
import com.movie.request.TheaterRequest;

public class TheaterConvertor {
    public static Theater theaterDtoToTheater(TheaterRequest theaterRequest){
        Theater theater = Theater.builder()
                .name(theaterRequest.getName())
                .address(theaterRequest.getAddress())
                .build();
        return theater;
    }
}
