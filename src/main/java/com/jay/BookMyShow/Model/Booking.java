package com.jay.BookMyShow.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "bookings")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
    @Column(nullable = false,unique = true)
    private String bookingNumber;
    @Column(nullable = false)
    private LocalDateTime dateTime;
    @ManyToOne
    @Column(name = "show_id",nullable = false)
    private User user;
    @Column(nullable = false)
    private  String status;
    @Column(nullable = false)
    private Double amount;
@OneToMany(mappedBy = "booking", cascade =CascadeType.ALL)

    private List<ShowSeat> showSeats;
@OneToOne(cascade = CascadeType.ALL)
@JoinColumn(name = "payment_id")
private Payment payment;



}
