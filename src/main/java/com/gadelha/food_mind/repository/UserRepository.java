package com.gadelha.food_mind.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import com.gadelha.food_mind.model.User;
import java.util.List;


@Repository
public interface UserRepository extends JpaRepository<User , UUID> {
    UserDetails findByEmail(String email);
    User findUserByEmail(String email);
}
