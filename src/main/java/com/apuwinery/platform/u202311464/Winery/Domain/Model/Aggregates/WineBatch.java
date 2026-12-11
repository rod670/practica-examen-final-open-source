package com.apuwinery.platform.u202311464.Winery.Domain.Model.Aggregates;

import com.apuwinery.platform.u202311464.Shared.Domain.Model.aggregates.AuditableAbstractAggregateRoot;
import com.apuwinery.platform.u202311464.Shared.Domain.Model.valueObjects.Metrics;
import com.apuwinery.platform.u202311464.Winery.Domain.Model.valueObjects.RipeningStatus;
import lombok.Getter;
import lombok.Setter;

import java.util.regex.Pattern;

@Getter
@Setter
public class WineBatch extends AuditableAbstractAggregateRoot<WineBatch> {

    private static final Pattern BATCH_CODE_PATTERN = Pattern.compile("^APU-BATCH-\\d{5}$");

    private String batchCode;
    private Integer bottleEstimate;
    private Metrics fermentationMetrics;
    private Long lastOrderId;
    private boolean criticalLockActive;
    private Long version;

    // Constructor de negocio: valida invariantes antes de crear el objeto
    public WineBatch(String batchCode, Integer bottleEstimate, Metrics fermentationMetrics) {
        if (batchCode == null || !BATCH_CODE_PATTERN.matcher(batchCode).matches()) {
            throw new IllegalArgumentException("Batch code must follow APU-BATCH-XXXXX.");
        }
        if (bottleEstimate == null || bottleEstimate < 50 || bottleEstimate > 1500) {
            throw new IllegalArgumentException("Bottle estimate must be between 50 and 1500.");
        }
        if (fermentationMetrics == null) {
            throw new IllegalArgumentException("Fermentation metrics are required.");
        }
        this.batchCode = batchCode;
        this.bottleEstimate = bottleEstimate;
        this.fermentationMetrics = fermentationMetrics;
        this.criticalLockActive = false;
    }

    // Constructor vacío necesario para reconstruir desde base de datos
    public WineBatch() {
    }

    // Regla de negocio: ¿Está listo para embotellar?
    public boolean isReadyForBottling() {
        boolean validAcidity = fermentationMetrics != null && fermentationMetrics.phLevel() <= 3.65;
        boolean notLocked = !(lastOrderId != null && criticalLockActive);
        return validAcidity && notLocked;
    }

    // Estado calculado dinámicamente
    public RipeningStatus getRipeningStatus() {
        return isReadyForBottling() ? RipeningStatus.READY : RipeningStatus.FERMENTING;
    }

    // Actualiza el estado cuando llega una orden desde Sales
    public void registerOrderAllocation(Long orderId, boolean isCritical) {
        this.lastOrderId = orderId;
        this.criticalLockActive = isCritical;
    }
}