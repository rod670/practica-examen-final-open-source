package com.apuwinery.platform.u202311464.Sales.Domain.Model.Commands;

import java.time.LocalDateTime;

public record CreateWineOrderCommand(
        String orderCode,
        Long wineBatchId,
        Integer bottleCount,
        String orderPriority,
        LocalDateTime orderedAt
) {
}