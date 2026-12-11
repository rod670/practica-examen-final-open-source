package com.apuwinery.platform.u202311464.Winery.Domain.Model.Events;

import java.time.LocalDateTime;

public record OrderPlacedEvent(
        Long wineBatchId,
        Long orderId,
        String orderPriority,
        LocalDateTime orderedAt
) {
}