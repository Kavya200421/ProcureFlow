package com.procureflow.dto;

import com.procureflow.entity.SupplierStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// A "request" DTO represents the JSON the CLIENT sends to us (e.g. from Postman).
// We never let the client send us a full Entity directly - that would let them
// set fields like "id" that they shouldn't control.
public class SupplierRequestDto {

    @NotBlank(message = "supplierName is required")
    private String supplierName;

    @NotBlank(message = "email is required")
    @Email(message = "email must be a valid email address")
    private String email;

    private String phone;

    private String category;

    @NotNull(message = "status is required (ACTIVE or INACTIVE)")
    private SupplierStatus status;

    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public SupplierStatus getStatus() { return status; }
    public void setStatus(SupplierStatus status) { this.status = status; }
}
