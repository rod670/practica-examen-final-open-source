package com.apuwinery.platform.u202311464.Winery.Infrastructure.Persistence.JPA.Adapters;

import com.apuwinery.platform.u202311464.Shared.Domain.Model.valueObjects.Metrics;
import com.apuwinery.platform.u202311464.Winery.Domain.Model.Aggregates.WineBatch;
import com.apuwinery.platform.u202311464.Winery.Domain.Repositories.WineBatchRepository;
import com.apuwinery.platform.u202311464.Winery.Infrastructure.Persistence.JPA.entities.WineBatchEntity;
import com.apuwinery.platform.u202311464.Winery.Infrastructure.Persistence.JPA.repositories.JpaWineBatchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class WineBatchRepositoryImpl implements WineBatchRepository {

    private final JpaWineBatchRepository jpaRepository;

    @Override
    public WineBatch save(WineBatch batch) {
        WineBatchEntity entity = toEntity(batch);
        WineBatchEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<WineBatch> findById(Long id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public boolean existsByBatchCode(String batchCode) {
        return jpaRepository.existsByBatchCode(batchCode);
    }

    @Override
    public List<WineBatch> findAll() {
        return jpaRepository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public long count() {
        return jpaRepository.count();
    }

    private WineBatchEntity toEntity(WineBatch domain) {
        WineBatchEntity entity = new WineBatchEntity();
        entity.setId(domain.getId());
        entity.setBatchCode(domain.getBatchCode());
        entity.setBottleEstimate(domain.getBottleEstimate());
        entity.setPhLevel(domain.getFermentationMetrics().phLevel());
        entity.setSugarDensity(domain.getFermentationMetrics().sugarDensity());
        entity.setLastOrderId(domain.getLastOrderId());
        entity.setCriticalLockActive(domain.isCriticalLockActive());
        entity.setVersion(domain.getVersion());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setUpdatedAt(domain.getUpdatedAt());
        return entity;
    }

    private WineBatch toDomain(WineBatchEntity entity) {
        WineBatch domain = new WineBatch();
        domain.setId(entity.getId());
        domain.setBatchCode(entity.getBatchCode());
        domain.setBottleEstimate(entity.getBottleEstimate());
        domain.setFermentationMetrics(new Metrics(entity.getPhLevel(), entity.getSugarDensity()));
        domain.setLastOrderId(entity.getLastOrderId());
        domain.setCriticalLockActive(entity.isCriticalLockActive());
        domain.setVersion(entity.getVersion());
        domain.setCreatedAt(entity.getCreatedAt());
        domain.setUpdatedAt(entity.getUpdatedAt());
        return domain;
    }
}