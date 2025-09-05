package com.movie.services;

import com.movie.Entities.Theater;
import com.movie.Entities.TheaterSeat;
import com.movie.convertor.TheaterConvertor;
import com.movie.enums.SeatType;
import com.movie.exceptions.TheaterDoesNotExists;
import com.movie.exceptions.TheaterIsExists;
import com.movie.repositories.TheaterRepository;
import com.movie.request.TheaterRequest;
import com.movie.request.TheaterSeatRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheaterService {

    @Autowired
    private TheaterRepository theaterRepository;

    public String addTheater(TheaterRequest theaterRequest) {
        if (theaterRepository.findByAddress(theaterRequest.getAddress()) != null) {
            throw new TheaterIsExists();
        }
        Theater theater = TheaterConvertor.theaterDtoToTheater(theaterRequest);
        theaterRepository.save(theater);
        return "Theater hase been saved successfully";
    }


    public String addTheaterSeat(TheaterSeatRequest theaterSeatRequest) {
        if (theaterRepository.findByAddress(theaterSeatRequest.getAddress()) == null) {
            throw new TheaterDoesNotExists();
        }
        Integer noOfSeatsInRow = theaterSeatRequest.getNoOfSeatInRow();
        Integer noOfPremiumSeat = theaterSeatRequest.getGetNoOfPremiumSeat();
        Integer noOfClassicSeat = theaterSeatRequest.getNoOfClassicSeat();
        String address = theaterSeatRequest.getAddress();

        Theater theater = theaterRepository.findByAddress(address);
        List<TheaterSeat> seatList = theater.getTheaterSeatList();

        int counter = 1;
        int fill = 0;
        char ch = 'A';
        for (int i = 1; i <= noOfClassicSeat; i++) {
            String seatNo = Integer.toString(counter) + ch;
            ch++;
            fill++;
            if (fill == noOfSeatsInRow) {
                fill = 0;
                counter++;
                ch = 'A';
            }
            TheaterSeat theaterSeat = new TheaterSeat();
            theaterSeat.setSeatNo(seatNo);
            theaterSeat.setTheater(theater);
            theaterSeat.setSeatType(SeatType.CLASSIC);
            seatList.add(theaterSeat);
        }

        for (int i = 1; i <= noOfPremiumSeat; i++) {
            String seatNo = Integer.toString(counter) + ch;
            ch++;
            fill++;
            if (fill == noOfSeatsInRow) {
                fill = 0;
                counter++;
                ch = 'A';
            }
            TheaterSeat theaterSeat = new TheaterSeat();
            theaterSeat.setSeatNo(seatNo);
            theaterSeat.setTheater(theater);
            theaterSeat.setSeatType(SeatType.PREMIUM);
            seatList.add(theaterSeat);
        }
        return "Seat has been added";
    }
}
