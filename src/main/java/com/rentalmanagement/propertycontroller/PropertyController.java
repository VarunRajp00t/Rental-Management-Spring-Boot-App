package com.rentalmanagement.propertycontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rentalmanagement.entity.Property;
import com.rentalmanagement.service.PropertyService;

@RestController
@RequestMapping("/property")
public class PropertyController {
	@Autowired
	private PropertyService propertyService;

	@PostMapping
	public ResponseEntity<Property> add(@RequestBody Property property) {
		Property addProperty = propertyService.add(property);
		return ResponseEntity.status(HttpStatus.CREATED).body(addProperty);
	}

	@GetMapping
	public ResponseEntity<List<Property>> get() {
		List<Property> property = propertyService.get();
		return ResponseEntity.ok(property);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id ){
		propertyService.delete(id);
		return ResponseEntity.ok("Property deleted successfully " + id);
	}
}
