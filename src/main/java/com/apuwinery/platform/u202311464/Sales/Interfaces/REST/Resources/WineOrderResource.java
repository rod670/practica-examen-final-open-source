package com.apuwinery.platform.u202311464.Sales.Interfaces.REST.Resources;

import java.time.LocalDateTime;

public record WineOrderResource(
        Long id,
        String orderCode,
        Long wineBatchId,
        Integer bottleCount,
        String orderPriority,
        LocalDateTime orderedAt
) {
}
