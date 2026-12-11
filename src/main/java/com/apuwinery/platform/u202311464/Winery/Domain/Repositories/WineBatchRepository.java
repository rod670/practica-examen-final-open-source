package com.apuwinery.platform.u202311464.Winery.Domain.Repositories;

import com.apuwinery.platform.u202311464.Winery.Domain.Model.Aggregates.WineBatch;
import java.util.List;
import java.util.Optional;

public interface WineBatchRepository {
    WineBatch save(WineBatch wineBatch);
    Optional<WineBatch> findById(Long id);
    boolean existsByBatchCode(String batchCode);
    List<WineBatch> findAll();
    long count();
}