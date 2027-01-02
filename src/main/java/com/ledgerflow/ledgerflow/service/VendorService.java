package com.ledgerflow.ledgerflow.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.ledgerflow.ledgerflow.dto.CreateVendorRequestDTO;
import com.ledgerflow.ledgerflow.entity.Vendor;
import com.ledgerflow.ledgerflow.exception.VendorNotFoundException;
import com.ledgerflow.ledgerflow.mapper.VendorMapper;
import com.ledgerflow.ledgerflow.repository.VendorRepository;
@Service
public class VendorService {

	private final VendorRepository vendorRepository;
	private final VendorMapper mapper;
	
	public VendorService(VendorRepository vendorRepository,VendorMapper mapper) {
		this.vendorRepository=vendorRepository;
		this.mapper=mapper;
	}
	
	
	public Vendor saveVendor(CreateVendorRequestDTO dto) {
		Vendor vendor=mapper.toEntity(dto);
		return vendorRepository.save(vendor);
	}
	
	public Vendor getVendorById(Long id){
		return vendorRepository.findById(id).orElseThrow(() -> new VendorNotFoundException("Vendor Not Found :"+id));
	}
	
	public Page<Vendor> getAllVendors(Pageable pageable){
		return vendorRepository.findAll(pageable);
	}
}
