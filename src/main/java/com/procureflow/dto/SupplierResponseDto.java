package com.procureflow.dto;

import com.procureflow.entity.SupplierStatus;

// A "response" DTO represents the JSON we SEND BACK to the client.
// Keeping it separate from the Entity means the database structure can change
// later without breaking whatever is consuming our API.
public class SupplierResponseDto {

    private Long id;
    private String supplierName;
    private String email;
    private String phone;
    private String category;
    private SupplierStatus status;

    public SupplierResponseDto() {
    }

    public SupplierResponseDto(Long id, String supplierName, String email, String phone,
                                String category, SupplierStatus status) {
        this.id = id;
        this.supplierName = supplierName;
        this.email = email;
        this.phone = phone;
        this.category = category;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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
