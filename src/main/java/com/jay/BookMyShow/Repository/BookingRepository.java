package com.jay.BookMyShow.Repository;

import com.jay.BookMyShow.Model.Booking;
import com.jay.BookMyShow.Model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking,Long> {
    List<Booking>findByUserId(Long UserId);
    Optional<Booking>findByBookingNumber(String bookingNumber);
    List<Booking>findByShowId(Long id);
}
