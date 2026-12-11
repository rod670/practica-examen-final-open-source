package com.apuwinery.platform.u202311464.Winery.Interfaces.ACL;

public interface WineryContextFacade {
    boolean existsBatchById(Long wineBatchId);
    boolean isBatchReadyForBottling(Long wineBatchId);
}