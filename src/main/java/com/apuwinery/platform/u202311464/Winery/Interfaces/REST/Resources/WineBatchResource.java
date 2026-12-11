package com.apuwinery.platform.u202311464.Winery.Interfaces.REST.Resources;


public record WineBatchResource(
        Long id,
        String batchCode,
        Integer bottleEstimate,
        Double phLevel,
        Double sugarDensity,
        Long lastOrderId,
        String ripeningStatus
) {
}