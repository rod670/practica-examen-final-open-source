package com.apuwinery.platform.u202311464.Sales.Application.Internal.OutboundServices.ACL;

import com.apuwinery.platform.u202311464.Winery.Interfaces.ACL.WineryContextFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ExternalWineryService {

    private final WineryContextFacade wineryContextFacade;

    public boolean existsBatchById(Long wineBatchId) {
        return wineryContextFacade.existsBatchById(wineBatchId);
    }

    public boolean isBatchReadyForBottling(Long wineBatchId) {
        return wineryContextFacade.isBatchReadyForBottling(wineBatchId);
    }
}