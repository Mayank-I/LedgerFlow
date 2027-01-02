package com.ledgerflow.ledgerflow.mapper;

import org.springframework.stereotype.Component;

import com.ledgerflow.ledgerflow.dto.CreateVendorRequestDTO;
import com.ledgerflow.ledgerflow.entity.Vendor;

@Component
public class VendorMapper {

	public Vendor toEntity(CreateVendorRequestDTO dto) {
		return new Vendor(dto.name(), dto.email(), dto.phone(), dto.address(), dto.gstin(), dto.status());
	}
}
