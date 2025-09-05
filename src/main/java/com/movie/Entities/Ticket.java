//package com.movie.Entities;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.Builder;
//import lombok.NoArgsConstructor;
//import org.hibernate.annotations.CreationTimestamp;
//import org.hibernate.annotations.ManyToAny;
//
//import javax.persistence.*;
//
//@Entity
//@Table(name = "tickets_tab")
//@Data
//@Builder
//@NoArgsConstructor
//@AllArgsConstructor
//public class Ticket {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer id;
//
//    private Integer totalTicketPrice;
//
//    private String bookSeats;
//
//    @CreationTimestamp
//    private Data bookAt;
//
//    @ManyToOne
//    @JoinColumn
//    private Show show;
//
//    @ManyToOne
//    @JoinColumn
//    private User user;
//}
