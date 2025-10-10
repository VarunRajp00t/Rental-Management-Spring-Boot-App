package com.rentalmanagement.ownercontroller;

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

import com.rentalmanagement.entity.Owner;
import com.rentalmanagement.service.OwnerService;

@RestController
@RequestMapping("/owner")
public class OwnerController {

	@Autowired
	private OwnerService ownerService;
	
	@PostMapping("/add")
	public ResponseEntity<Owner> add(@RequestBody Owner owner){
		Owner addOwner = ownerService.add(owner);
		return ResponseEntity.status(HttpStatus.CREATED).body(addOwner);
	}
	
	
	@GetMapping
	public ResponseEntity<List<Owner>> get(){
		List<Owner> getOwner= ownerService.get();
		
		return ResponseEntity.ok(getOwner);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Owner> update(@PathVariable Long id , @RequestBody Owner ownerDetails){
		Owner owner = ownerService.update(id, ownerDetails);
		
		return ResponseEntity.ok(owner);
		
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id){
		ownerService.delete(id);
		
		return ResponseEntity.status(HttpStatus.OK).body("Owner deleted Successfully !");
		
	}
}
