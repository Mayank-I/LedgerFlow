package com.ledgerflow.ledgerflow.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.ledgerflow.ledgerflow.entity.Vendor;
import com.ledgerflow.ledgerflow.exception.VendorNotFoundException;
import com.ledgerflow.ledgerflow.repository.VendorRepository;
@Service
public class VendorService {

	private final VendorRepository vendorRepository;
	
	public VendorService(VendorRepository vendorRepository) {
		this.vendorRepository=vendorRepository;
	}
	
	public Vendor saveVendor(Vendor vendor) {
		return vendorRepository.save(vendor);
	}
	
	public Vendor getVendorById(Long id){
		return vendorRepository.findById(id).orElseThrow(() -> new VendorNotFoundException("Vendor Not Found :"+id));
	}
	
	public Page<Vendor> getAllVendors(Pageable pageable){
		return vendorRepository.findAll(pageable);
	}
}
