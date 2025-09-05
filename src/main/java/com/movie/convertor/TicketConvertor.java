//package com.movie.convertor;
//
//import com.movie.Entities.Show;
//import com.movie.Entities.Ticket;
//import com.movie.response.TicketResponse;
//
//public class TicketConvertor {
//    public static TicketResponse returnTicket(Show show, Ticket ticket) {
//        TicketResponse ticketResponseDto = TicketResponse.builder()
//                .bookSeats(ticket.getBookSeats())
//                .address(show.getTheater().getAddress())
//                .theaterName(show.getTheater().getName())
//                .movieName(show.getMovie().getMovieName())
//                .bookAt(show.getDate())
//                .time(show.getTime())
//                .totalPrice(ticket.getTotalTicketPrice())
//                .build();
//        return ticketResponseDto;
//    }
//}
