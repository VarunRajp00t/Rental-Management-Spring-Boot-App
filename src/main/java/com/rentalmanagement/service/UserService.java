package com.rentalmanagement.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.rentalmanagement.entity.User;
import com.rentalmanagement.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public User add(User user) {

		String encodePassword = passwordEncoder.encode(user.getPassword());
		user.setPassword(encodePassword);
		User savedUser = userRepository.save(user);

		return savedUser;
	}

	public List<User> getAll() {
		return userRepository.findAll();
	}

	public Optional<User> findByEmailId(String emailId) {
		return userRepository.findByEmailId(emailId);
	}

	public Optional<User> findByPhoneNumber(String phoneNumber) {
		return userRepository.findByPhoneNumber(phoneNumber);
	}

	public User update(Long id, User userDetails) {
		User user = userRepository.findById(id).orElse(null);

		if (user != null) {
			user.setEmailId(userDetails.getEmailId());
			user.setPhoneNumber(userDetails.getPhoneNumber());
			user.setName(userDetails.getName());
			return userRepository.save(user);
		}
		return null;
	}

	public User login(String emailId, String password) {
		User user = userRepository.findByEmailId(emailId).orElse(null);
		if (user != null && user.getPassword().equals(password)) {
			return user;
		}
		return null;
	}

	public void delete(Long id) {
		userRepository.deleteById(id);

	}

}
