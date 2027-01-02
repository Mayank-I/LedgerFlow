package com.ledgerflow.ledgerflow.controller;

import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ledgerflow.ledgerflow.dto.CreateVendorRequestDTO;
import com.ledgerflow.ledgerflow.entity.Vendor;
import com.ledgerflow.ledgerflow.service.VendorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class VendorController {

	private final VendorService vendorService;
	private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("name", "email", "status", "createdAt");

	public VendorController(VendorService vendorService) {
		this.vendorService = vendorService;
	}

	@GetMapping("/vendors/{id}")
	public Vendor getVendor(@PathVariable Long id) {
		return vendorService.getVendorById(id);

	}

	@PostMapping("/vendors")
	public ResponseEntity<Vendor> createVendor(@Valid @RequestBody CreateVendorRequestDTO dto) {
		Vendor saveVendor = vendorService.saveVendor(dto);
		return new ResponseEntity<Vendor>(saveVendor, HttpStatus.CREATED);
	}

	@GetMapping("/vendors")
	public Page<Vendor> getAllVendors(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size, @RequestParam(required = false) String sort) {


		if (page < 0) {
			throw new IllegalArgumentException("Page must be greater than or equal to 0");
		}

		if (size < 1 || size > 100) {
			throw new IllegalArgumentException("Page size must be between 1 and 100");
		}

		Pageable pageable;

		if (sort == null) {
			pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "id"));
		} else {
			String[] parts = sort.split(",", -1);

			if (parts.length != 2) {
				throw new IllegalArgumentException("Sort format must be field,direction (e.g. name,asc)");
			}

			String field = parts[0].trim();
			String direction = parts[1].trim();

			if (field.isBlank() || direction.isBlank()) {
				throw new IllegalArgumentException("Sort field and direction cannot be blank");
			}

			if (!ALLOWED_SORT_FIELDS.contains(field)) {
				throw new IllegalArgumentException("Invalid sorting field: " + field);
			}

			if (!direction.equalsIgnoreCase("ASC") && !direction.equalsIgnoreCase("DESC")) {
				throw new IllegalArgumentException("Sort direction must be ASC or DESC");
			}

			pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.fromString(direction), field));
		}

		return vendorService.getAllVendors(pageable);
	}
}
