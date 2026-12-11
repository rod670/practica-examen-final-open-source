package com.apuwinery.platform.u202311464.Sales.Infrastructure.Persistence.JPA.Repositories;

import com.apuwinery.platform.u202311464.Sales.Infrastructure.Persistence.JPA.Entities.WineOrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaWineOrderRepository extends JpaRepository<WineOrderEntity, Long> {
    boolean existsByOrderCode(String orderCode);
}