package com.example.kisaandisha.repositories;

import com.example.kisaandisha.enities.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<Users,Long> {

    Optional<Users> findByMobileNumber(String mobileNumber);
}
