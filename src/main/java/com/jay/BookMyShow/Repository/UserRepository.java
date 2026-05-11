package com.jay.BookMyShow.Repository;

import com.jay.BookMyShow.Model.Theater;
import com.jay.BookMyShow.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
Optional<User> findByEmail(String email);
Boolean existingByEmail(String email);

}
