package com.apuwinery.platform.u202311464.Winery.Interfaces.REST.Transform;

import com.apuwinery.platform.u202311464.Winery.Domain.Model.Aggregates.WineBatch;
import com.apuwinery.platform.u202311464.Winery.Interfaces.REST.Resources.WineBatchResource;

public class WineBatchResourceFromEntityAssembler {
    public static WineBatchResource toResourceFromEntity(WineBatch entity) {
        return new WineBatchResource(
                entity.getId(),
                entity.getBatchCode(),
                entity.getBottleEstimate(),
                entity.getFermentationMetrics().phLevel(),
                entity.getFermentationMetrics().sugarDensity(),
                entity.getLastOrderId(),
                entity.getRipeningStatus().name()
        );
    }
}
