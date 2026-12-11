package com.apuwinery.platform.u202311464.Winery.Application.Internal.CommandServices;

import com.apuwinery.platform.u202311464.Shared.Domain.Model.valueObjects.Metrics;
import com.apuwinery.platform.u202311464.Shared.Domain.Model.valueObjects.Result;
import com.apuwinery.platform.u202311464.Winery.Domain.Model.Aggregates.WineBatch;
import com.apuwinery.platform.u202311464.Winery.Domain.Model.Commands.CreateWineBatchCommand;
import com.apuwinery.platform.u202311464.Winery.Domain.Repositories.WineBatchRepository;
import com.apuwinery.platform.u202311464.Winery.Domain.Services.WineBatchCommandService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WineBatchCommandServicesImpl implements WineBatchCommandService {

    private final WineBatchRepository repository;

    @Override
    public Result<WineBatch> handle(CreateWineBatchCommand command) {
        if (repository.existsByBatchCode(command.batchCode())) {
            return Result.failure("CONFLICT", "Batch code already exists: " + command.batchCode());
        }
        try {
            Metrics metrics = new Metrics(command.phLevel(), command.sugarDensity());
            WineBatch batch = new WineBatch(command.batchCode(), command.bottleEstimate(), metrics);
            return Result.success(repository.save(batch));
        } catch (IllegalArgumentException e) {
            return Result.failure("BAD_REQUEST", e.getMessage());
        }
    }
}