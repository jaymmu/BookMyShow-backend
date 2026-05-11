package com.jay.BookMyShow.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor


public class SeatDto {
    private String id;
    private Integer SeatNumber;
    private String SeatType;
    private Double basePrice;
}
