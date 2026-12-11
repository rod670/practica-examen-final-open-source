package com.apuwinery.platform.u202311464.Sales.Domain.Model.Aggregates;

import com.apuwinery.platform.u202311464.Sales.Domain.Model.ValueObjects.OrderPriority;
import com.apuwinery.platform.u202311464.Shared.Domain.Model.aggregates.AuditableAbstractAggregateRoot;
import com.apuwinery.platform.u202311464.Winery.Domain.Model.Events.OrderPlacedEvent;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class WineOrder extends AuditableAbstractAggregateRoot<WineOrder> {

    private String orderCode;
    private Long wineBatchId;
    private Integer bottleCount;
    private OrderPriority orderPriority;
    private LocalDateTime orderedAt;

    public WineOrder(String orderCode, Long wineBatchId, Integer bottleCount, String priorityRaw, LocalDateTime orderedAt) {
        if (orderCode == null || orderCode.isBlank()) {
            throw new IllegalArgumentException("Order code is required.");
        }
        if (wineBatchId == null || wineBatchId <= 0) {
            throw new IllegalArgumentException("Wine batch ID must be positive.");
        }
        if (bottleCount == null || bottleCount <= 0) {
            throw new IllegalArgumentException("Bottle count must be greater than zero.");
        }
        if (priorityRaw == null) {
            throw new IllegalArgumentException("Order priority is required.");
        }
        OrderPriority parsedPriority;
        try {
            parsedPriority = OrderPriority.valueOf(priorityRaw.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Order priority must be NORMAL or CRITICAL.");
        }
        if (orderedAt == null || orderedAt.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Order date cannot be in the future.");
        }

        this.orderCode = orderCode.trim();
        this.wineBatchId = wineBatchId;
        this.bottleCount = bottleCount;
        this.orderPriority = parsedPriority;
        this.orderedAt = orderedAt;
    }

    public WineOrder() {
    }

    public void notifyOrderPlaced() {
        registerEvent(new OrderPlacedEvent(
                this.wineBatchId,
                this.getId(),
                this.orderPriority.name(),
                this.orderedAt
        ));
    }
}