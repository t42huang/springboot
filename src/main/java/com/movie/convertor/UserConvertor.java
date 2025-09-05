package com.movie.convertor;

import com.movie.Entities.User;
import com.movie.request.UserRequest;

public class UserConvertor {
    public static User userDtoToUser(UserRequest userRequest){
        User user = User.builder()
                .name(userRequest.getName())
                .address(userRequest.getAddress())
                .emailId(userRequest.getEmailId())
                .mobileNo(userRequest.getMobileNo())
//                .ticketList(userRequest.getTicketList())
                .build();

        return user;
    }
}
