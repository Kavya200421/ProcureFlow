package com.procureflow.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

// @Entity tells Spring/Hibernate: "this class maps to a database table."
// By default the table will be named "supplier" (lowercase class name).
@Entity
@Table(name = "suppliers")
public class Supplier {

    // @Id marks the primary key.
    // @GeneratedValue tells the database to auto-increment this value (1, 2, 3, ...).
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String supplierName;

    @Column(nullable = false, unique = true)
    private String email;

    private String phone;

    private String category;

    @Enumerated(EnumType.STRING)
    private SupplierStatus status;

    // ONE supplier can have MANY purchase orders.
    // mappedBy = "supplier" means the PurchaseOrder entity owns the foreign key column.
    // cascade = ALL means: if you delete a Supplier, its orders are deleted too (keeps demo data clean).
    // orphanRemoval = true means: if an order is removed from this list, it gets deleted from the DB.
    @OneToMany(mappedBy = "supplier", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PurchaseOrder> purchaseOrders = new ArrayList<>();

    public Supplier() {
    }

    public Supplier(String supplierName, String email, String phone, String category, SupplierStatus status) {
        this.supplierName = supplierName;
        this.email = email;
        this.phone = phone;
        this.category = category;
        this.status = status;
    }

    // Getters and setters - Spring/Hibernate and Jackson (JSON conversion) rely on these.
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

    public List<PurchaseOrder> getPurchaseOrders() { return purchaseOrders; }
    public void setPurchaseOrders(List<PurchaseOrder> purchaseOrders) { this.purchaseOrders = purchaseOrders; }
}
