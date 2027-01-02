package com.ledgerflow.ledgerflow.dto;

import com.ledgerflow.ledgerflow.entity.VendorStatus;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateVendorRequestDTO(
		@NotBlank @Size(max=150) String name,
		@NotBlank @Email @Size(max=200)String email,
		@NotBlank @Pattern(regexp="^\\+?[0-9]{10,14}$") String phone,
		@NotBlank @Size(max = 255) String address,
		@NotBlank @Pattern(regexp = "^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z][1-9A-Z]Z[0-9A-Z]$") String gstin,
		VendorStatus status) {
}
