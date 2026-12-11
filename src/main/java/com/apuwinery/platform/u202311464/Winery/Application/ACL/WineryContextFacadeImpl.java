package com.apuwinery.platform.u202311464.Winery.Application.ACL;

import com.apuwinery.platform.u202311464.Winery.Domain.Model.Aggregates.WineBatch;
import com.apuwinery.platform.u202311464.Winery.Domain.Services.WineBatchQueryServices;
import com.apuwinery.platform.u202311464.Winery.Interfaces.ACL.WineryContextFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WineryContextFacadeImpl implements WineryContextFacade {

    private final WineBatchQueryServices queryService;

    @Override
    public boolean existsBatchById(Long wineBatchId) {
        return queryService.findById(wineBatchId).isPresent();
    }

    @Override
    public boolean isBatchReadyForBottling(Long wineBatchId) {
        return queryService.findById(wineBatchId)
                .map(WineBatch::isReadyForBottling)
                .orElse(false);
    }
}