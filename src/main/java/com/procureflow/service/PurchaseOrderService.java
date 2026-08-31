package com.procureflow.service;

import com.procureflow.dto.OrderStatusUpdateDto;
import com.procureflow.dto.PurchaseOrderRequestDto;
import com.procureflow.dto.PurchaseOrderResponseDto;
import com.procureflow.entity.PurchaseOrder;
import com.procureflow.entity.Supplier;
import com.procureflow.exception.ResourceNotFoundException;
import com.procureflow.repository.PurchaseOrderRepository;
import com.procureflow.repository.SupplierRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PurchaseOrderService {

    private final PurchaseOrderRepository purchaseOrderRepository;
    private final SupplierRepository supplierRepository;

    public PurchaseOrderService(PurchaseOrderRepository purchaseOrderRepository,
                                 SupplierRepository supplierRepository) {
        this.purchaseOrderRepository = purchaseOrderRepository;
        this.supplierRepository = supplierRepository;
    }

    public PurchaseOrderResponseDto createOrder(PurchaseOrderRequestDto dto) {
        Supplier supplier = supplierRepository.findById(dto.getSupplierId())
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with id: " + dto.getSupplierId()));

        PurchaseOrder order = new PurchaseOrder();
        order.setProductName(dto.getProductName());
        order.setQuantity(dto.getQuantity());
        order.setUnitPrice(dto.getUnitPrice());
        // Business rule: totalAmount = quantity * unitPrice. Calculated on the server,
        // never trusted from the client, so it can never be faked in a request.
        order.setTotalAmount(dto.getUnitPrice().multiply(java.math.BigDecimal.valueOf(dto.getQuantity())));
        order.setOrderDate(LocalDate.now());
        order.setStatus(com.procureflow.entity.OrderStatus.CREATED);
        order.setSupplier(supplier);

        PurchaseOrder saved = purchaseOrderRepository.save(order);
        return toResponseDto(saved);
    }

    public List<PurchaseOrderResponseDto> getAllOrders() {
        return purchaseOrderRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    public PurchaseOrderResponseDto getOrderById(Long id) {
        return toResponseDto(findOrderOrThrow(id));
    }

    public PurchaseOrderResponseDto updateOrder(Long id, PurchaseOrderRequestDto dto) {
        PurchaseOrder order = findOrderOrThrow(id);

        Supplier supplier = supplierRepository.findById(dto.getSupplierId())
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with id: " + dto.getSupplierId()));

        order.setProductName(dto.getProductName());
        order.setQuantity(dto.getQuantity());
        order.setUnitPrice(dto.getUnitPrice());
        order.setTotalAmount(dto.getUnitPrice().multiply(java.math.BigDecimal.valueOf(dto.getQuantity())));
        order.setSupplier(supplier);

        PurchaseOrder updated = purchaseOrderRepository.save(order);
        return toResponseDto(updated);
    }

    public void deleteOrder(Long id) {
        PurchaseOrder order = findOrderOrThrow(id);
        purchaseOrderRepository.delete(order);
    }

    public PurchaseOrderResponseDto updateStatus(Long id, OrderStatusUpdateDto dto) {
        PurchaseOrder order = findOrderOrThrow(id);
        order.setStatus(dto.getStatus());
        PurchaseOrder updated = purchaseOrderRepository.save(order);
        return toResponseDto(updated);
    }

    public List<PurchaseOrderResponseDto> getOrdersBySupplier(Long supplierId) {
        return purchaseOrderRepository.findBySupplierId(supplierId)
                .stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    // Public so the controller can fetch the raw entity for the AI summary feature.
    public PurchaseOrder findOrderOrThrow(Long id) {
        return purchaseOrderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Purchase order not found with id: " + id));
    }

    private PurchaseOrderResponseDto toResponseDto(PurchaseOrder order) {
        return new PurchaseOrderResponseDto(
                order.getId(),
                order.getProductName(),
                order.getQuantity(),
                order.getUnitPrice(),
                order.getTotalAmount(),
                order.getOrderDate(),
                order.getStatus(),
                order.getSupplier().getId(),
                order.getSupplier().getSupplierName()
        );
    }
}
