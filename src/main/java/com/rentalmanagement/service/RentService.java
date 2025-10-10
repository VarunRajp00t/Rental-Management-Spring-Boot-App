package com.rentalmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rentalmanagement.entity.Rent;
import com.rentalmanagement.repository.RentRepository;
import com.rentalmanagement.repository.UserRepository;

@Service
public class RentService {

	@Autowired
	private RentRepository rentRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	public Rent add(Rent rent) {
		return rentRepository.save(rent);
	}
	
	public List<Rent> get(){
		return rentRepository.findAll();
	}

	public Rent update(Long rentId ,Rent rentDetails) {
		Rent rent = rentRepository.findById(rentId).orElseThrow(()-> new IllegalArgumentException("Rent not found with id: " + rentId));
		
		rent.setDueRent(rentDetails.getDueRent());
		rent.setMonth(rentDetails.getMonth());
		rent.setYear(rentDetails.getYear());
		rent.setStatus(rentDetails.getStatus());
		
		return rentRepository.save(rent);
	}
	
	public void delete(Long id ) {
		rentRepository.deleteById(id);
	}
	
	
}
