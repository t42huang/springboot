//package com.movie.services;
//
//import com.movie.Entities.Show;
//import com.movie.Entities.ShowSeat;
//import com.movie.Entities.Ticket;
//import com.movie.Entities.User;
//import com.movie.convertor.TicketConvertor;
//import com.movie.exceptions.SeatNotAvailable;
//import com.movie.exceptions.ShowDoesExists;
//import com.movie.exceptions.UserDoesNotExists;
//import com.movie.repositories.ShowRepository;
//import com.movie.repositories.TicketRepository;
//import com.movie.request.TicketRequest;
//import com.movie.repositories.UserRepository;
//import com.movie.response.TicketResponse;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
////https://www.youtube.com/watch?v=lEW1QQ2u85U
//@Service
//public class TicketService {
//    @Autowired
//    private TicketRepository ticketRepository;
//
//    @Autowired
//    private ShowRepository showRepository;
//
//    @Autowired
//    private UserRepository userRepository;
//
//    public TicketResponse ticketBooking(TicketRequest ticketRequest) throws ShowDoesExists, UserDoesNotExists {
//        Optional<Show> showOpt = showRepository.findById(ticketRequest.getShowId());
//
//        if(showOpt.isEmpty()){
//            throw new ShowDoesExists();
//        }
//        Optional<User> userOpt = userRepository.findById(ticketRequest.getUserId());
//        if(userOpt.isEmpty()){
//            throw new UserDoesNotExists();
//        }
//        User user = userOpt.get();
//        Show show = showOpt.get();
//
//        Boolean isSeatAvailable = isSeatAvailable(show.getShowSeatList(), ticketRequest.getRequestSeats());
//        if (!isSeatAvailable){
//            try {
//                throw new SeatNotAvailable();
//            } catch (SeatNotAvailable e) {
//                e.printStackTrace();
//            }
//        }
//
//        Integer getPriceAndAssigneSeats = getPriceAndAssignSeats(show.getShowSeatList(),
//                ticketRequest.getRequestSeats());
//
//        String seats = listToString(ticketRequest.getRequestSeats());
//
//        Ticket ticket = new Ticket();
//        ticket.setTotalTicketPrice(getPriceAndAssigneSeats);
//        ticket.setBookSeats(seats);
//        ticket.setUser(user);
//        ticket.setShow(show);
//        ticket = ticketRepository.save(ticket);
//
//        user.getTicketList().add(ticket);
//        show.getTicketList().add(ticket);
//        userRepository.save(user);
//        showRepository.save(show);
//
//        return TicketConvertor.returnTicket(show, ticket);
//    }
//
//    private Integer getPriceAndAssignSeats(List<ShowSeat> showSeatList, List<String> requestSeats) {
//        Integer totalAmount = 0;
//        for (ShowSeat showSeat: showSeatList){
//            if(requestSeats.contains(showSeat.getSeatNo())){
//                totalAmount += showSeat.getPrice();
//                showSeat.setAvailable(Boolean.FALSE);
//            }
//        }
//        return totalAmount;
//    }
//
//    private String listToString(List<String> requestSeats) {
//        StringBuilder sb = new StringBuilder();
//        for(String s: requestSeats){
//            sb.append(s).append(",");
//        }
//        return sb.toString();
//    }
//
//    private Boolean isSeatAvailable(List<ShowSeat> showSeatList, List<String> requestSeats) {
//        for (ShowSeat showSeat: showSeatList){
//            String seatNo = showSeat.getSeatNo();
//            if(requestSeats.contains(seatNo) && !showSeat.isAvailable()){
//                return false;
//            }
//        }
//        return true;
//    }
//
//
//}
//
