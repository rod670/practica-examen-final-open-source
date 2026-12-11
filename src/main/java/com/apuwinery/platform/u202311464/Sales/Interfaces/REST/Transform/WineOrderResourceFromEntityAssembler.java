package com.apuwinery.platform.u202311464.Sales.Interfaces.REST.Transform;

import com.apuwinery.platform.u202311464.Sales.Domain.Model.Aggregates.WineOrder;
import com.apuwinery.platform.u202311464.Sales.Interfaces.REST.Resources.WineOrderResource;

public class WineOrderResourceFromEntityAssembler {
    public static WineOrderResource toResourceFromEntity(WineOrder entity) {
        return new WineOrderResource(
                entity.getId(),
                entity.getOrderCode(),
                entity.getWineBatchId(),
                entity.getBottleCount(),
                entity.getOrderPriority().name(),
                entity.getOrderedAt()
        );
    }
}