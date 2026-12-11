package com.apuwinery.platform.u202311464.Sales.Domain.Services;

import com.apuwinery.platform.u202311464.Sales.Domain.Model.Aggregates.WineOrder;
import com.apuwinery.platform.u202311464.Sales.Domain.Model.Commands.CreateWineOrderCommand;
import com.apuwinery.platform.u202311464.Shared.Domain.Model.valueObjects.Result;

public interface WineOrderCommandService {
    Result<WineOrder> handle(CreateWineOrderCommand command);
}