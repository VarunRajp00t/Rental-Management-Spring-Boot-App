package com.rentalmanagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rentalmanagement.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findByEmailId(String emailId);
	boolean existsByEmailId(String email);
	Optional<User> findByPhoneNumber(String phoneNumber);
	boolean existsByPhoneNumber(String phoneNumber);

}
