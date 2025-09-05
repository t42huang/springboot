package com.movie.controllers;

import com.movie.request.TheaterRequest;
import com.movie.request.TheaterSeatRequest;
import com.movie.services.TheaterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Theaters", description = "Theater management APIs")
@RestController
@RequestMapping("/theater")
public class TheaterController {
    @Autowired
    private TheaterService theaterService;

    @Operation(summary = "Add new theater", description = "Create a new theater entry in the system")
    @PostMapping("/addNew")
    public ResponseEntity<String> addTheater(@RequestBody TheaterRequest theaterRequest){
        try {
            String result = theaterService.addTheater(theaterRequest);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("addTheaterSeat")
    public ResponseEntity<String> addTheaderSeat(@RequestBody TheaterSeatRequest theaterSeatRequest){

        try {
            String result = theaterService.addTheaterSeat(theaterSeatRequest);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
}


