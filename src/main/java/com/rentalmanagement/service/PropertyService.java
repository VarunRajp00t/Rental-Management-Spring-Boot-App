package com.rentalmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rentalmanagement.entity.Property;
import com.rentalmanagement.repository.OwnerRepository;
import com.rentalmanagement.repository.PropertyRepository;
import com.rentalmanagement.repository.UserRepository;

@Service
public class PropertyService {
	@Autowired
	private PropertyRepository propertyRepository;

	private OwnerRepository ownerRepository;

	private UserRepository userRepository;

	public Property add(Property property) {
		return propertyRepository.save(property);
	}

	public List<Property> get() {
		return propertyRepository.findAll();
	}

	public Property update(Long id, Property propertyDetails) {
		Property property = propertyRepository.findById(id).orElse(null);
		if (property != null) {
			property.setPropertyNumber(propertyDetails.getPropertyNumber());
			property.setAddress(propertyDetails.getAddress());
			property.setCity(propertyDetails.getCity());
			property.setPincode(propertyDetails.getPincode());
			property.setOwner(propertyDetails.getOwner());

			return propertyRepository.save(property);

		}
		return null;
	}
	
	public void delete(Long id ) {
		propertyRepository.deleteById(id);
	}

}
