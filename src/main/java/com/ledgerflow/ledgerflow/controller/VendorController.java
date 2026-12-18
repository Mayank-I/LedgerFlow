package com.ledgerflow.ledgerflow.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ledgerflow.ledgerflow.entity.Vendor;
import com.ledgerflow.ledgerflow.service.VendorService;

@RestController
@RequestMapping("/api")
public class VendorController {

	private final VendorService vendorService;
	
	public VendorController(VendorService vendorService) {
		this.vendorService=vendorService;
	}
	@GetMapping("/vendors/{id}")
	public Vendor getVendor(@PathVariable Long id) {
		 return vendorService.getVendorById(id);
		
	}
	
}
