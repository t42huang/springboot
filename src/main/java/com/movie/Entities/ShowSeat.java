package com.movie.Entities;

import com.movie.enums.SeatType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "show_seats_tab")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShowSeat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private boolean isAvailable;
    private boolean isFoodContains;
    @ManyToOne
    @JoinColumn(name = "show_id")
    private Show show;
    private String seatNo;
    private SeatType seatType;
    private Integer price;
}
