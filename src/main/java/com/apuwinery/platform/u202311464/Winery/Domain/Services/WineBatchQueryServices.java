package com.apuwinery.platform.u202311464.Winery.Domain.Services;

import com.apuwinery.platform.u202311464.Winery.Domain.Model.Aggregates.WineBatch;
import com.apuwinery.platform.u202311464.Winery.Domain.Model.Queries.GetAllWineBatchQuery;
import java.util.List;
import java.util.Optional;

public interface WineBatchQueryServices {
    List<WineBatch> handle(GetAllWineBatchQuery query);
    Optional<WineBatch> findById(Long id);
}