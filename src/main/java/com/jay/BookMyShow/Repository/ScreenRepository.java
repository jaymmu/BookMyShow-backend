package com.jay.BookMyShow.Repository;

import com.jay.BookMyShow.Model.Payment;
import com.jay.BookMyShow.Model.Screen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ScreenRepository extends JpaRepository<Screen,Long> {
List<Screen> findByTheaterId(Long theaterId);
}
