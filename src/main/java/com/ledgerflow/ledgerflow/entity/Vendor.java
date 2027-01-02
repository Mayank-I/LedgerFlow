package com.ledgerflow.ledgerflow.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "vendors")
public class Vendor {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Size(max = 150)
	@Column(name = "vendor_name", nullable = false, length = 150)
	private String name;

	@NotBlank
	@Email
	@Size(max = 200)
	@Column(nullable = false, length = 200)
	private String email;

	@NotBlank
	@Pattern(regexp = "^\\+?[0-9]{10,14}$")
	@Column(nullable = false, length = 15)
	private String phone;

	@NotBlank
	@Column(nullable = false)
	@Size(max = 255)
	private String address;

	@NotBlank
	@Pattern(regexp = "^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z][1-9A-Z]Z[0-9A-Z]$")
	@Column(nullable = false, unique = true, length = 15)
	private String gstin;
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private VendorStatus status = VendorStatus.ACTIVE;
	@Column(nullable = false, updatable = false)
	private LocalDateTime createdAt;
	@Column(nullable = false)
	private LocalDateTime updatedAt;

	@PrePersist
	protected void onCreate() {
		createdAt = LocalDateTime.now();
		updatedAt = LocalDateTime.now();
	}

	@PreUpdate
	protected void onUpdate() {
		updatedAt = LocalDateTime.now();
	}

	protected Vendor() {
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getGstin() {
		return gstin;
	}

	public void setGstin(String gstin) {
		this.gstin = gstin;
	}

	public VendorStatus getStatus() {
		return status;
	}

	public void setStatus(VendorStatus status) {
		this.status = status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public Vendor(String name,String email,String phone,String address,String gstin,VendorStatus status) {
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.address = address;
		this.gstin = gstin;
		this.status = status!=null?status:VendorStatus.ACTIVE;
	}
	
	

}
