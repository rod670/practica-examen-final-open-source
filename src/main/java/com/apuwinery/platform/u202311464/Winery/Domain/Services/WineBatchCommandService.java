package com.apuwinery.platform.u202311464.Winery.Domain.Services;

import com.apuwinery.platform.u202311464.Shared.Domain.Model.valueObjects.Result;
import com.apuwinery.platform.u202311464.Winery.Domain.Model.Aggregates.WineBatch;
import com.apuwinery.platform.u202311464.Winery.Domain.Model.Commands.CreateWineBatchCommand;

public interface WineBatchCommandService {
    Result<WineBatch> handle(CreateWineBatchCommand command);
}