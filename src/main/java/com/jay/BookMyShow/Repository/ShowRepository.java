package com.jay.BookMyShow.Repository;

import com.jay.BookMyShow.Model.Payment;
import com.jay.BookMyShow.Model.Show;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ShowRepository extends JpaRepository<Show,Long> {
List<Show> findByMovieId(Long movieId);
    List<Show> findByScreenId(Long screenId);
    List<Show> findByStartTimeBetween(LocalDateTime start,LocalDateTime end);
    List<Show> findByMovie_IdAndScreen_Theater_City(Long movieId,String city);
}
