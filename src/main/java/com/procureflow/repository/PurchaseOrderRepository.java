package com.procureflow.repository;

import com.procureflow.entity.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {

    // "findBySupplierId" -> SELECT * FROM purchase_orders WHERE supplier_id = ?
    // Spring Data JPA understands "SupplierId" refers to the id field of the
    // "supplier" relationship on PurchaseOrder.
    List<PurchaseOrder> findBySupplierId(Long supplierId);
}
