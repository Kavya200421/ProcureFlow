package com.procureflow.service;

import com.procureflow.dto.SupplierRequestDto;
import com.procureflow.dto.SupplierResponseDto;
import com.procureflow.entity.Supplier;
import com.procureflow.exception.ResourceNotFoundException;
import com.procureflow.repository.SupplierRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

// @Service marks this as a "business logic" bean. Controllers should stay thin
// (just handle HTTP in/out) - all the actual decision-making happens here.
@Service
public class SupplierService {

    private final SupplierRepository supplierRepository;

    // Constructor injection: Spring sees this is the only constructor and
    // automatically passes in a SupplierRepository bean. Preferred over
    // @Autowired on a field because it makes dependencies explicit and testable.
    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    public SupplierResponseDto createSupplier(SupplierRequestDto dto) {
        Supplier supplier = new Supplier(
                dto.getSupplierName(),
                dto.getEmail(),
                dto.getPhone(),
                dto.getCategory(),
                dto.getStatus()
        );
        Supplier saved = supplierRepository.save(supplier);
        return toResponseDto(saved);
    }

    public List<SupplierResponseDto> getAllSuppliers() {
        return supplierRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    public SupplierResponseDto getSupplierById(Long id) {
        Supplier supplier = findSupplierOrThrow(id);
        return toResponseDto(supplier);
    }

    public SupplierResponseDto updateSupplier(Long id, SupplierRequestDto dto) {
        Supplier supplier = findSupplierOrThrow(id);
        supplier.setSupplierName(dto.getSupplierName());
        supplier.setEmail(dto.getEmail());
        supplier.setPhone(dto.getPhone());
        supplier.setCategory(dto.getCategory());
        supplier.setStatus(dto.getStatus());
        Supplier updated = supplierRepository.save(supplier);
        return toResponseDto(updated);
    }

    public void deleteSupplier(Long id) {
        Supplier supplier = findSupplierOrThrow(id);
        supplierRepository.delete(supplier);
    }

    public List<SupplierResponseDto> getSuppliersByCategory(String category) {
        return supplierRepository.findByCategory(category)
                .stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    // Shared helper: look up a supplier, or throw a 404-triggering exception.
    // Package-private-ish (public here so PurchaseOrderService can reuse the pattern
    // via SupplierRepository directly - see PurchaseOrderService).
    private Supplier findSupplierOrThrow(Long id) {
        return supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with id: " + id));
    }

    // Manual Entity -> DTO mapping. Simple and explicit - easy to explain in an interview.
    private SupplierResponseDto toResponseDto(Supplier supplier) {
        return new SupplierResponseDto(
                supplier.getId(),
                supplier.getSupplierName(),
                supplier.getEmail(),
                supplier.getPhone(),
                supplier.getCategory(),
                supplier.getStatus()
        );
    }
}
