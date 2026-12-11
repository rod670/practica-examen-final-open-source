package com.apuwinery.platform.u202311464.Sales.Interfaces.REST.Transform;

import com.apuwinery.platform.u202311464.Sales.Domain.Model.Commands.CreateWineOrderCommand;
import com.apuwinery.platform.u202311464.Sales.Interfaces.REST.Resources.CreateWineOrderResource;

public class CreateWineOrderCommandFromResourceAssembler {
    public static CreateWineOrderCommand toCommandFromResource(CreateWineOrderResource resource) {
        return new CreateWineOrderCommand(
                resource.orderCode(),
                resource.wineBatchId(),
                resource.bottleCount(),
                resource.orderPriority(),
                resource.orderedAt()
        );
    }
}
