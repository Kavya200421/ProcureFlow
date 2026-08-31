package com.procureflow.controller;

import com.procureflow.dto.SupplierRequestDto;
import com.procureflow.dto.SupplierResponseDto;
import com.procureflow.service.SupplierService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController = @Controller + @ResponseBody.
// It tells Spring: "every method's return value should be written directly into
// the HTTP response body as JSON", instead of being resolved to an HTML view
// (which is what plain @Controller is normally used for, e.g. with Thymeleaf).
@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    // @PostMapping handles HTTP POST -> used for CREATING a new resource.
    // @Valid triggers the validation annotations inside SupplierRequestDto
    // (e.g. @NotBlank) BEFORE this method's body even runs.
    // @RequestBody tells Spring: "convert the incoming JSON into a SupplierRequestDto object."
    @PostMapping
    public ResponseEntity<SupplierResponseDto> createSupplier(@Valid @RequestBody SupplierRequestDto dto) {
        SupplierResponseDto created = supplierService.createSupplier(dto);
        // ResponseEntity lets us control the exact HTTP status code (201 CREATED) and body together.
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // @GetMapping handles HTTP GET -> used for READING data. Never changes anything on the server.
    @GetMapping
    public ResponseEntity<List<SupplierResponseDto>> getAllSuppliers() {
        return ResponseEntity.ok(supplierService.getAllSuppliers());
    }

    // @PathVariable pulls the {id} segment out of the URL, e.g. /api/suppliers/5 -> id = 5.
    @GetMapping("/{id}")
    public ResponseEntity<SupplierResponseDto> getSupplierById(@PathVariable Long id) {
        return ResponseEntity.ok(supplierService.getSupplierById(id));
    }

    // @PutMapping handles HTTP PUT -> used for fully UPDATING an existing resource.
    @PutMapping("/{id}")
    public ResponseEntity<SupplierResponseDto> updateSupplier(@PathVariable Long id,
                                                                @Valid @RequestBody SupplierRequestDto dto) {
        return ResponseEntity.ok(supplierService.updateSupplier(id, dto));
    }

    // @DeleteMapping handles HTTP DELETE -> used for DELETING a resource.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSupplier(@PathVariable Long id) {
        supplierService.deleteSupplier(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<SupplierResponseDto>> getSuppliersByCategory(@PathVariable String category) {
        return ResponseEntity.ok(supplierService.getSuppliersByCategory(category));
    }
}
