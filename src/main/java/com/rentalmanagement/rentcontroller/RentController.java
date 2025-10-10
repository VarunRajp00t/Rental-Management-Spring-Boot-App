package com.rentalmanagement.rentcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rentalmanagement.entity.Rent;
import com.rentalmanagement.service.RentService;

@RestController
@RequestMapping("/rent")
public class RentController {

	@Autowired
	private RentService rentService;
	
	@PostMapping
	public ResponseEntity<Rent> add( @RequestBody Rent rent) {
		Rent addRent = rentService.add(rent);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(addRent);		
	}
	
	@GetMapping
	public ResponseEntity<List<Rent>> get(){
		return ResponseEntity.ok(rentService.get());
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Rent> update(@PathVariable Long id,@RequestBody Rent rentDetails){
		Rent rent = rentService.update(id,rentDetails);
		
		return ResponseEntity.ok(rent);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable  Long id){
		rentService.delete(id);
		return ResponseEntity.ok("Property deleted successfully "+id);
	}
}
