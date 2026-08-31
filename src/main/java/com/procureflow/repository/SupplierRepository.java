package com.procureflow.repository;

import com.procureflow.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// @Repository is not even needed here explicitly - extending JpaRepository
// already makes Spring treat this as a repository bean.
// JpaRepository<Supplier, Long> gives us save(), findAll(), findById(), deleteById()
// etc. for FREE, with zero SQL written by us.
public interface SupplierRepository extends JpaRepository<Supplier, Long> {

    // Spring Data JPA reads this method NAME and auto-generates the SQL query.
    // "findByCategory" -> SELECT * FROM suppliers WHERE category = ?
    List<Supplier> findByCategory(String category);
}
