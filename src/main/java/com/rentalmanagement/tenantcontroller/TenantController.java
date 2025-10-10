package com.rentalmanagement.tenantcontroller;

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

import com.rentalmanagement.entity.Tenant;
import com.rentalmanagement.service.TenantService;

@RestController
@RequestMapping("/tenant")
public class TenantController {

	@Autowired
private	TenantService tenantService;
	
	@PostMapping
	public ResponseEntity<Tenant> add(@RequestBody Tenant tenant){
		Tenant addTenant = tenantService.add(tenant);
		return ResponseEntity.status(HttpStatus.CREATED).body(addTenant);
	}
	
	@GetMapping
	public ResponseEntity<List<Tenant>> get(){
		List<Tenant> getTenant = tenantService.get();
		
		return ResponseEntity.ok(getTenant);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Tenant> update(@PathVariable Long id , Tenant tenantDetails){
		Tenant tenant = tenantService.update(id, tenantDetails);
		return ResponseEntity.ok(tenant);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id){
		tenantService.delete(id);
		return ResponseEntity.status(HttpStatus.OK).body("Tenant deleted successfully");
	}
	
}
