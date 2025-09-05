//package com.movie.controllers;
//
//import com.movie.exceptions.ShowDoesExists;
//import com.movie.exceptions.UserDoesNotExists;
//import com.movie.request.TicketRequest;
//import com.movie.response.TicketResponse;
//import com.movie.services.TicketService;
//import io.swagger.annotations.Api;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@Api(tags = "Ticket")
//@RestController
//@RequestMapping("/ticket")
//public class TicketController {
//
//    @Autowired
//    private TicketService ticketService;
//
//    @PostMapping("/book")
//    public ResponseEntity<Object> ticketBooking(@RequestBody TicketRequest ticketRequest){
//        try{
//            TicketResponse result = null;
//            try {
//                result = ticketService.ticketBooking(ticketRequest);
//            } catch (ShowDoesExists e) {
//                e.printStackTrace();
//            } catch (UserDoesNotExists e) {
//                e.printStackTrace();
//            }
//            return new ResponseEntity<>(result, HttpStatus.CREATED);
//        }catch (Exception e){
//            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
//        }
//    }
//}
