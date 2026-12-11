package com.apuwinery.platform.u202311464.Sales.Infrastructure.Persistence.JPA.Adapters;

import com.apuwinery.platform.u202311464.Sales.Domain.Model.Aggregates.WineOrder;
import com.apuwinery.platform.u202311464.Sales.Domain.Repositories.WineOrderRepository;
import com.apuwinery.platform.u202311464.Sales.Infrastructure.Persistence.JPA.Entities.WineOrderEntity;
import com.apuwinery.platform.u202311464.Sales.Infrastructure.Persistence.JPA.Repositories.JpaWineOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class WineOrderRepositoryImpl implements WineOrderRepository {

    private final JpaWineOrderRepository jpaRepository;

    @Override
    public WineOrder save(WineOrder order) {
        WineOrderEntity entity = toEntity(order);
        WineOrderEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public boolean existsByOrderCode(String orderCode) {
        return jpaRepository.existsByOrderCode(orderCode);
    }

    private WineOrderEntity toEntity(WineOrder domain) {
        WineOrderEntity entity = new WineOrderEntity();
        entity.setId(domain.getId());
        entity.setOrderCode(domain.getOrderCode());
        entity.setWineBatchId(domain.getWineBatchId());
        entity.setBottleCount(domain.getBottleCount());
        entity.setOrderPriority(domain.getOrderPriority());
        entity.setOrderedAt(domain.getOrderedAt());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setUpdatedAt(domain.getUpdatedAt());
        return entity;
    }

    private WineOrder toDomain(WineOrderEntity entity) {
        WineOrder domain = new WineOrder();
        domain.setId(entity.getId());
        domain.setOrderCode(entity.getOrderCode());
        domain.setWineBatchId(entity.getWineBatchId());
        domain.setBottleCount(entity.getBottleCount());
        domain.setOrderPriority(entity.getOrderPriority());
        domain.setOrderedAt(entity.getOrderedAt());
        domain.setCreatedAt(entity.getCreatedAt());
        domain.setUpdatedAt(entity.getUpdatedAt());
        return domain;
    }
}