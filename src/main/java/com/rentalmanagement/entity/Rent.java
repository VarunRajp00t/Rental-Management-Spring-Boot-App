package com.rentalmanagement.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "rents")
public class Rent {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String month;
	private String year;
	private BigDecimal dueRent;
	private String status;
	
	@ManyToOne
	@JoinColumn(name = "tenant_id")
	private Tenant tenant;
	
	@ManyToOne
	@JoinColumn(name="owner_id")
	private Owner owner;
	
}