package com.movie.Entities;

import com.movie.enums.Gender;
import com.movie.enums.Language;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users_tab")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    private String address;

    @Enumerated(value = EnumType.STRING)
    private Gender gender;

    @Column(nullable = true)
    private String mobileNo;

    @Column(unique = true)
    private Integer emailId;

//    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
//    private List<Ticket> ticketList = new ArrayList<>();
}
