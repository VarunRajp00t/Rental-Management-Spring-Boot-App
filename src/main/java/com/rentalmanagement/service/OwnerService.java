package com.rentalmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.rentalmanagement.entity.Owner;
import com.rentalmanagement.entity.Tenant;
import com.rentalmanagement.entity.User;
import com.rentalmanagement.repository.OwnerRepository;
import com.rentalmanagement.repository.PropertyRepository;
import com.rentalmanagement.repository.TenantRepository;
import com.rentalmanagement.repository.UserRepository;

@Service
public class OwnerService {

	@Autowired
	private OwnerRepository ownerRepository;

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private TenantRepository tenantReposiory;
	
	@Autowired
	private PropertyRepository propertyRepository;

	public Owner add(Owner owner) {

		if (owner.getUser() == null || owner.getUser().getId() == null) {
			throw new RuntimeException("User id is required to create an Owner");
		}

		User existingUser = userRepository.findById(owner.getUser().getId())
				.orElseThrow(() -> new RuntimeException("User not found with id : " + owner.getUser().getId()));

		owner.setUser(existingUser);

		return ownerRepository.save(owner);
	}
	
	
	public List<Owner> get(){
		return ownerRepository.findAll();
	}

	public Owner update(Long id , Owner ownerDetails) {
		Owner owner = ownerRepository.findById(id).orElse(null);
		
		if(owner!=null) {
			owner.setProperties(ownerDetails.getProperties());
			owner.setTenants(ownerDetails.getTenants());
			owner.setUser(ownerDetails.getUser());
			
			return ownerRepository.save(owner);
		}
		return null;
	}
	
	public void delete(Long id) {
		ownerRepository.deleteById(id);
	}
	
	
	
	
//	  public Tenant addTenant(@PathVariable String emailId,@RequestBody Tenant
//	  tenantDetails) {
//	  
//	  }
	 
	 
	
}
