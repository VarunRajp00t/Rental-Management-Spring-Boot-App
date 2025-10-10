package com.rentalmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rentalmanagement.entity.Tenant;
import com.rentalmanagement.entity.User;
import com.rentalmanagement.repository.OwnerRepository;
import com.rentalmanagement.repository.TenantRepository;
import com.rentalmanagement.repository.UserRepository;

@Service
public class TenantService {

    private final OwnerRepository ownerRepository;
	@Autowired
	private TenantRepository tenantRepository;

	@Autowired
	private UserRepository userRepository;

    TenantService(OwnerRepository ownerRepository) {
        this.ownerRepository = ownerRepository;
    }

	public Tenant add(Tenant tenant) {
		return tenantRepository.save(tenant);
	}

	public List<Tenant> get() {
		return tenantRepository.findAll();
	}

	public Tenant update(Long id, Tenant tenantDetails) {
		Tenant tenant = tenantRepository.findById(id).orElse(null);

		if (tenant != null) {
			tenant.setFlatNumber(tenantDetails.getFlatNumber());
			tenant.setMonthlyRent(tenantDetails.getMonthlyRent());
			tenant.setFloorNumber(tenantDetails.getFloorNumber());
			tenant.setProperty(tenantDetails.getProperty());
			tenant.setSecurityDeposite(tenantDetails.getSecurityDeposite());
			tenant.setStartDate(tenantDetails.getStartDate());
			tenant.setOwner(tenantDetails.getOwner());
			return tenantRepository.save(tenant);
		}

		return null;
	}
	
	public void delete(Long id) {
		tenantRepository.deleteById(id);
	}

}
