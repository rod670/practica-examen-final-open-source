package com.apuwinery.platform.u202311464.Winery.Domain.Model.Commands;

public record CreateWineBatchCommand(
        String batchCode,
        Integer bottleEstimate,
        Double phLevel,
        Double sugarDensity
) {
}