package com.logistics.Logistic.Management.repository;

import com.logistics.Logistic.Management.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // You can add custom queries here later if needed
    Optional<User> findByUsername(String username);
}
