package com.apuwinery.platform.u202311464.Shared.Domain.Model.valueObjects;

public record Metrics(Double phLevel, Double sugarDensity) {
    public Metrics {
        if (phLevel == null || phLevel <= 0)
            throw new IllegalArgumentException("pH level must be positive.");
        if (sugarDensity == null || sugarDensity < 0)
            throw new IllegalArgumentException("Sugar density must be non-negative.");
    }
}