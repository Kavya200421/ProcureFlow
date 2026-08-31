package com.procureflow.controller;

import com.procureflow.dto.OrderStatusUpdateDto;
import com.procureflow.dto.OrderSummaryResponseDto;
import com.procureflow.dto.PurchaseOrderRequestDto;
import com.procureflow.dto.PurchaseOrderResponseDto;
import com.procureflow.entity.PurchaseOrder;
import com.procureflow.service.AiSummaryService;
import com.procureflow.service.PurchaseOrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class PurchaseOrderController {

    private final PurchaseOrderService purchaseOrderService;
    private final AiSummaryService aiSummaryService;

    public PurchaseOrderController(PurchaseOrderService purchaseOrderService, AiSummaryService aiSummaryService) {
        this.purchaseOrderService = purchaseOrderService;
        this.aiSummaryService = aiSummaryService;
    }

    @PostMapping
    public ResponseEntity<PurchaseOrderResponseDto> createOrder(@Valid @RequestBody PurchaseOrderRequestDto dto) {
        return new ResponseEntity<>(purchaseOrderService.createOrder(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<PurchaseOrderResponseDto>> getAllOrders() {
        return ResponseEntity.ok(purchaseOrderService.getAllOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PurchaseOrderResponseDto> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(purchaseOrderService.getOrderById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PurchaseOrderResponseDto> updateOrder(@PathVariable Long id,
                                                                  @Valid @RequestBody PurchaseOrderRequestDto dto) {
        return ResponseEntity.ok(purchaseOrderService.updateOrder(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        purchaseOrderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<PurchaseOrderResponseDto> updateStatus(@PathVariable Long id,
                                                                   @Valid @RequestBody OrderStatusUpdateDto dto) {
        return ResponseEntity.ok(purchaseOrderService.updateStatus(id, dto));
    }

    @GetMapping("/supplier/{supplierId}")
    public ResponseEntity<List<PurchaseOrderResponseDto>> getOrdersBySupplier(@PathVariable Long supplierId) {
        return ResponseEntity.ok(purchaseOrderService.getOrdersBySupplier(supplierId));
    }

    // The AI feature. POST because it triggers work (an external API call),
    // even though it doesn't create a new stored resource.
    @PostMapping("/{id}/summary")
    public ResponseEntity<OrderSummaryResponseDto> getOrderSummary(@PathVariable Long id) {
        PurchaseOrder order = purchaseOrderService.findOrderOrThrow(id);

        String summary = aiSummaryService.generateOrderSummary(
                order.getSupplier().getSupplierName(),
                order.getProductName(),
                order.getQuantity(),
                order.getUnitPrice(),
                order.getTotalAmount(),
                order.getStatus().name()
        );

        return ResponseEntity.ok(new OrderSummaryResponseDto(order.getId(), summary));
    }
}
