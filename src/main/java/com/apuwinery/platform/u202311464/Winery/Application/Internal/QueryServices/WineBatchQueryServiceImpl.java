package com.apuwinery.platform.u202311464.Winery.Application.Internal.QueryServices;

import com.apuwinery.platform.u202311464.Winery.Domain.Model.Aggregates.WineBatch;
import com.apuwinery.platform.u202311464.Winery.Domain.Model.Queries.GetAllWineBatchQuery;
import com.apuwinery.platform.u202311464.Winery.Domain.Repositories.WineBatchRepository;
import com.apuwinery.platform.u202311464.Winery.Domain.Services.WineBatchQueryServices;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WineBatchQueryServiceImpl implements WineBatchQueryServices {

    private final WineBatchRepository repository;

    @Override
    public List<WineBatch> handle(GetAllWineBatchQuery query) {
        return repository.findAll();
    }

    @Override
    public Optional<WineBatch> findById(Long id) {
        return repository.findById(id);
    }
}