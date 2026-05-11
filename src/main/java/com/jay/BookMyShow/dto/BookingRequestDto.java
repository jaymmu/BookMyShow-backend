
package com.jay.BookMyShow.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class BookingRequestDto {
    private Long UserId;
    private Long ShowId;
    private List<Long>SeatIds;
    private String PaymentMethod;
}
