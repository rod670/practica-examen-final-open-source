package com.apuwinery.platform.u202311464.Sales.Domain.Repositories;

import com.apuwinery.platform.u202311464.Sales.Domain.Model.Aggregates.WineOrder;

public interface WineOrderRepository {
    WineOrder save(WineOrder wineOrder);
    boolean existsByOrderCode(String orderCode);
}