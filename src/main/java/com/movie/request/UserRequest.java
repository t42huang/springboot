package com.movie.request;

//import com.movie.Entities.Ticket;
import com.movie.enums.Gender;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class UserRequest {
    private String name;

    private String address;

    private Gender gender;

    private String mobileNo;

    private Integer emailId;

//    private List<Ticket> ticketList = new ArrayList<>();

}
