package com.rentalmanagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rentalmanagement.entity.Owner;
import com.rentalmanagement.entity.User;

@Repository
public interface OwnerRepository extends JpaRepository<Owner, Long> {

	Optional<User> findByUser(User user);

}
