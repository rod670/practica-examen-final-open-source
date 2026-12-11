package com.apuwinery.platform.u202311464.Winery.Application.Internal.EventHandlers;

import com.apuwinery.platform.u202311464.Winery.Domain.Model.Events.OrderPlacedEvent;
import com.apuwinery.platform.u202311464.Winery.Domain.Repositories.WineBatchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class OrderPlacedEventHandler {

    private final WineBatchRepository repository;

    @EventListener
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void on(OrderPlacedEvent event) {
        repository.findById(event.wineBatchId()).ifPresent(batch -> {
            if (batch.getLastOrderId() != null && batch.getLastOrderId().equals(event.orderId())) {
                return;
            }
            boolean isCritical = "CRITICAL".equalsIgnoreCase(event.orderPriority());
            batch.registerOrderAllocation(event.orderId(), isCritical);
            repository.save(batch);
        });
    }
}