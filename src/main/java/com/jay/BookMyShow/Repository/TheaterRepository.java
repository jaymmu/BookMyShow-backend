package com.jay.BookMyShow.Repository;

import com.jay.BookMyShow.Model.Show;
import com.jay.BookMyShow.Model.ShowSeat;
import com.jay.BookMyShow.Model.Theater;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TheaterRepository extends JpaRepository<Theater,Long> {
List<Theater> findByShowId(String city);

}
