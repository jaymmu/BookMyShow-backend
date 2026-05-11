package com.jay.BookMyShow.Repository;

import com.jay.BookMyShow.Model.Show;
import com.jay.BookMyShow.Model.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ShowSeatRepository extends JpaRepository<ShowSeat,Long> {
List<ShowSeat> findByshowId(Long movieId);
    List<ShowSeat> findByShowIdAndstatus(Long showId,String status);

}
