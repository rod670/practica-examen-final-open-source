package com.apuwinery.platform.u202311464.Sales.Interfaces.REST.Resources;

import java.time.LocalDateTime;

public record CreateWineOrderResource(
        String orderCode,
        Long wineBatchId,
        Integer bottleCount,
        String orderPriority,
        LocalDateTime orderedAt
) {
}